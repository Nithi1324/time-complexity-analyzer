const API_URL = 'http://localhost:8080/api/analyze';

document.getElementById('analyzeBtn').addEventListener('click', analyzeCode);

document.getElementById('code').addEventListener('keydown', function(e) {
    if (e.key === 'Tab') {
        e.preventDefault();
        const start = this.selectionStart;
        const end = this.selectionEnd;
        this.value = this.value.substring(0, start) + '    ' + this.value.substring(end);
        this.selectionStart = this.selectionEnd = start + 4;
    }
});

async function analyzeCode() {
    const code = document.getElementById('code').value;
    const language = document.getElementById('language').value;
    const analyzeBtn = document.getElementById('analyzeBtn');
    const resultSection = document.getElementById('resultSection');
    const errorSection = document.getElementById('errorSection');

    if (!code.trim()) {
        showError('Please enter some code to analyze');
        return;
    }

    resultSection.style.display = 'none';
    errorSection.style.display = 'none';

    analyzeBtn.disabled = true;
    analyzeBtn.textContent = 'Analyzing...';

    try {
        const response = await fetch(API_URL, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
            },
            body: JSON.stringify({
                code: code,
                language: language
            })
        });

        if (!response.ok) {
            throw new Error(`HTTP error! status: ${response.status}`);
        }

        const data = await response.json();

        if (data.complexity === 'Error') {
            showError(data.explanation);
        } else {
            showResult(data.complexity, data.explanation);
        }
    } catch (error) {
        console.error('Error:', error);
        showError(`Failed to analyze code: ${error.message}. Make sure the backend server is running on http://localhost:8080`);
    } finally {
        analyzeBtn.disabled = false;
        analyzeBtn.textContent = 'Analyze Complexity';
    }
}

function showResult(complexity, explanation) {
    const resultSection = document.getElementById('resultSection');
    const errorSection = document.getElementById('errorSection');
    const complexityBadge = document.getElementById('complexityBadge');
    const explanationText = document.getElementById('explanation');

    complexityBadge.textContent = complexity;
    explanationText.textContent = explanation;

    errorSection.style.display = 'none';
    resultSection.style.display = 'block';

    resultSection.scrollIntoView({ behavior: 'smooth', block: 'nearest' });
}

function showError(message) {
    const resultSection = document.getElementById('resultSection');
    const errorSection = document.getElementById('errorSection');
    const errorMessage = document.getElementById('errorMessage');

    errorMessage.textContent = message;

    resultSection.style.display = 'none';
    errorSection.style.display = 'block';

    errorSection.scrollIntoView({ behavior: 'smooth', block: 'nearest' });
}
