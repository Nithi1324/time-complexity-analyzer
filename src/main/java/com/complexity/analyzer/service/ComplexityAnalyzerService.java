package com.complexity.analyzer.service;

import org.springframework.stereotype.Service;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

@Service
public class ComplexityAnalyzerService {

    public String analyzeComplexity(String code, String language) {
        if (code == null || code.trim().isEmpty()) {
            return "O(1)";
        }

        code = removeComments(code, language);
        code = code.trim();

        if (hasThreeNestedLoops(code)) {
            return "O(n³)";
        }

        if (hasTwoNestedLoops(code)) {
            return "O(n²)";
        }

        if (hasLoopWithHalving(code)) {
            return "O(n log n)";
        }

        if (hasBinaryRecursion(code)) {
            return "O(2^n)";
        }

        if (hasSimpleRecursion(code)) {
            return "O(n)";
        }

        if (hasHalvingPattern(code)) {
            return "O(log n)";
        }

        if (hasSingleLoop(code)) {
            return "O(n)";
        }

        return "O(1)";
    }

    private String removeComments(String code, String language) {
        code = code.replaceAll("//.*", "");
        code = code.replaceAll("/\\*.*?\\*/", "");
        code = code.replaceAll("#.*", "");
        code = code.replaceAll("\"\"\".*?\"\"\"", "");
        return code;
    }

    private boolean hasSingleLoop(String code) {
        String loopPattern = "\\b(for|while)\\s*\\(";
        Pattern pattern = Pattern.compile(loopPattern);
        Matcher matcher = pattern.matcher(code);
        return matcher.find();
    }

    private boolean hasTwoNestedLoops(String code) {
        int loopCount = 0;
        int maxNestingLevel = 0;
        int currentNestingLevel = 0;

        Pattern loopPattern = Pattern.compile("\\b(for|while)\\s*\\(");
        Pattern openBrace = Pattern.compile("\\{");
        Pattern closeBrace = Pattern.compile("\\}");

        String[] lines = code.split("\n");
        for (String line : lines) {
            Matcher loopMatcher = loopPattern.matcher(line);
            if (loopMatcher.find()) {
                currentNestingLevel++;
                maxNestingLevel = Math.max(maxNestingLevel, currentNestingLevel);
                loopCount++;
            }

            Matcher closeMatcher = closeBrace.matcher(line);
            while (closeMatcher.find()) {
                if (currentNestingLevel > 0) {
                    currentNestingLevel--;
                }
            }
        }

        return maxNestingLevel >= 2;
    }

    private boolean hasThreeNestedLoops(String code) {
        int maxNestingLevel = 0;
        int currentNestingLevel = 0;

        Pattern loopPattern = Pattern.compile("\\b(for|while)\\s*\\(");
        Pattern closeBrace = Pattern.compile("\\}");

        String[] lines = code.split("\n");
        for (String line : lines) {
            Matcher loopMatcher = loopPattern.matcher(line);
            if (loopMatcher.find()) {
                currentNestingLevel++;
                maxNestingLevel = Math.max(maxNestingLevel, currentNestingLevel);
            }

            Matcher closeMatcher = closeBrace.matcher(line);
            while (closeMatcher.find()) {
                if (currentNestingLevel > 0) {
                    currentNestingLevel--;
                }
            }
        }

        return maxNestingLevel >= 3;
    }

    private boolean hasHalvingPattern(String code) {
        Pattern halvingPattern = Pattern.compile("(\\w+)\\s*[/]=\\s*2|" +
                                                 "(\\w+)\\s*=\\s*\\1\\s*/\\s*2");
        return halvingPattern.matcher(code).find();
    }

    private boolean hasLoopWithHalving(String code) {
        return hasSingleLoop(code) && hasHalvingPattern(code);
    }

    private boolean hasSimpleRecursion(String code) {
        Pattern functionPattern = Pattern.compile("(\\w+)\\s*\\([^)]*\\)\\s*\\{");
        Matcher functionMatcher = functionPattern.matcher(code);

        while (functionMatcher.find()) {
            String functionName = functionMatcher.group(1);
            int start = functionMatcher.start();
            int end = findMatchingBrace(code, functionMatcher.end() - 1);

            if (end != -1) {
                String functionBody = code.substring(start, end + 1);
                Pattern recursiveCallPattern = Pattern.compile("\\b" + functionName + "\\s*\\(");
                Matcher recursiveMatcher = recursiveCallPattern.matcher(functionBody);

                int callCount = 0;
                while (recursiveMatcher.find()) {
                    callCount++;
                }

                if (callCount == 1) {
                    return true;
                }
            }
        }

        return false;
    }

    private boolean hasBinaryRecursion(String code) {
        Pattern functionPattern = Pattern.compile("(\\w+)\\s*\\([^)]*\\)\\s*\\{");
        Matcher functionMatcher = functionPattern.matcher(code);

        while (functionMatcher.find()) {
            String functionName = functionMatcher.group(1);
            int start = functionMatcher.start();
            int end = findMatchingBrace(code, functionMatcher.end() - 1);

            if (end != -1) {
                String functionBody = code.substring(start, end + 1);
                Pattern recursiveCallPattern = Pattern.compile("\\b" + functionName + "\\s*\\(");
                Matcher recursiveMatcher = recursiveCallPattern.matcher(functionBody);

                int callCount = 0;
                while (recursiveMatcher.find()) {
                    callCount++;
                }

                if (callCount >= 2) {
                    return true;
                }
            }
        }

        return false;
    }

    private int findMatchingBrace(String code, int startPos) {
        int braceCount = 1;
        for (int i = startPos + 1; i < code.length(); i++) {
            if (code.charAt(i) == '{') {
                braceCount++;
            } else if (code.charAt(i) == '}') {
                braceCount--;
                if (braceCount == 0) {
                    return i;
                }
            }
        }
        return -1;
    }

    public String getExplanation(String complexity) {
        switch (complexity) {
            case "O(1)":
                return "Constant time - No loops or recursion detected";
            case "O(n)":
                return "Linear time - Single loop or simple recursion detected";
            case "O(n²)":
                return "Quadratic time - Two nested loops detected";
            case "O(n³)":
                return "Cubic time - Three nested loops detected";
            case "O(log n)":
                return "Logarithmic time - Halving pattern detected";
            case "O(n log n)":
                return "Linearithmic time - Loop with halving pattern detected";
            case "O(2^n)":
                return "Exponential time - Binary recursion detected";
            default:
                return "Unknown complexity";
        }
    }
}
