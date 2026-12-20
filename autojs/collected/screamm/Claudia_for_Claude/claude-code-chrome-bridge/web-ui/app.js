// Global state
let ws = null;
let currentTest = null;
let reconnectInterval = null;

// Initialize on page load
document.addEventListener('DOMContentLoaded', () => {
    connectWebSocket();
    checkServerHealth();
    setInterval(checkServerHealth, 30000); // Check every 30s
});

// WebSocket Connection
function connectWebSocket() {
    const wsUrl = 'ws://localhost:3000';

    try {
        ws = new WebSocket(wsUrl);

        ws.onopen = () => {
            console.log('Connected to bridge server');
            updateConnectionStatus(true);

            // Register as Web UI
            ws.send(JSON.stringify({ type: 'register_web_ui' }));

            // Clear reconnect interval if exists
            if (reconnectInterval) {
                clearInterval(reconnectInterval);
                reconnectInterval = null;
            }
        };

        ws.onmessage = (event) => {
            const data = JSON.parse(event.data);
            handleServerMessage(data);
        };

        ws.onerror = (error) => {
            console.error('WebSocket error:', error);
            showToast('Anslutningsfel till server', 'error');
        };

        ws.onclose = () => {
            console.log('Disconnected from server');
            updateConnectionStatus(false);

            // Attempt to reconnect
            if (!reconnectInterval) {
                reconnectInterval = setInterval(() => {
                    console.log('Attempting to reconnect...');
                    connectWebSocket();
                }, 5000);
            }
        };
    } catch (error) {
        console.error('Failed to connect:', error);
        updateConnectionStatus(false);
    }
}

// Handle messages from server
function handleServerMessage(data) {
    console.log('Received:', data.type);

    switch (data.type) {
        case 'registered':
            if (data.activeTests) {
                displayActiveTests(data.activeTests);
            }
            break;

        case 'new_test':
            addTestToUI(data.test);
            showToast('Nytt test mottaget från Claude Code!', 'success');
            break;

        case 'test_completed':
            markTestCompleted(data.testId);
            showToast('Test slutfört och skickat till Claude Code', 'success');
            break;

        case 'error':
            showToast(data.message, 'error');
            break;
    }
}

// Display active tests
function displayActiveTests(tests) {
    const container = document.getElementById('active-tests');

    if (tests.length === 0) {
        container.innerHTML = '<p class="placeholder">Inga aktiva tester.</p>';
        return;
    }

    container.innerHTML = '';
    tests.forEach(test => {
        if (test.status === 'pending') {
            addTestToUI(test);
        }
    });
}

// Add test card to UI
function addTestToUI(test) {
    const container = document.getElementById('active-tests');

    // Remove placeholder if exists
    const placeholder = container.querySelector('.placeholder');
    if (placeholder) {
        placeholder.remove();
    }

    const card = document.createElement('div');
    card.className = 'test-card';
    card.dataset.testId = test.testId;
    card.onclick = () => selectTest(test.testId);

    card.innerHTML = `
        <div class="test-header">
            <div>
                <h3>${test.description}</h3>
                <p style="color: var(--text-light); margin-top: 0.5rem;">
                    ${test.url}
                </p>
            </div>
            <span class="test-badge ${test.status}">${test.status}</span>
        </div>
        <div class="test-info">
            <div class="info-item">
                <strong>Test ID:</strong> <code>${test.testId}</code>
            </div>
            <div class="info-item">
                <strong>Skapad:</strong> ${new Date(test.timestamp).toLocaleString('sv-SE')}
            </div>
            <div class="info-item">
                <strong>Antal actions:</strong> ${test.actions.length}
            </div>
        </div>
    `;

    container.appendChild(card);
}

// Select and display test
function selectTest(testId) {
    // Find test data
    fetch(`http://localhost:3000/api/tests/${testId}`)
        .then(res => res.json())
        .then(data => {
            currentTest = data.test;
            displayTestExecution(data.test);

            // Update UI
            document.querySelectorAll('.test-card').forEach(card => {
                card.classList.remove('active');
            });
            document.querySelector(`[data-test-id="${testId}"]`)?.classList.add('active');
        })
        .catch(error => {
            showToast('Kunde inte ladda test', 'error');
            console.error(error);
        });
}

// Display test execution area
function displayTestExecution(test) {
    const area = document.getElementById('execution-area');
    area.style.display = 'block';

    document.getElementById('test-title').textContent = test.description;
    document.getElementById('test-description').textContent =
        `Detta test kommer att köras på ${test.url}`;

    const urlLink = document.getElementById('test-url');
    urlLink.href = test.url;
    urlLink.textContent = test.url;

    document.getElementById('test-id').textContent = test.testId;

    // Display actions
    const actionsList = document.getElementById('actions-list');
    actionsList.innerHTML = '';

    if (test.actions.length === 0) {
        actionsList.innerHTML = '<li>Öppna sidan och inspektera den manuellt</li>';
    } else {
        test.actions.forEach(action => {
            const li = document.createElement('li');
            li.textContent = formatAction(action);
            actionsList.appendChild(li);
        });
    }

    // Scroll to execution area
    area.scrollIntoView({ behavior: 'smooth', block: 'start' });
}

// Format action for display
function formatAction(action) {
    switch (action.type) {
        case 'click':
            return `Klicka på element: "${action.selector}"`;
        case 'input':
            return `Skriv "${action.value}" i fält: "${action.selector}"`;
        case 'wait':
            return `Vänta ${action.ms}ms`;
        case 'scroll':
            return `Scrolla till "${action.selector}"`;
        case 'screenshot':
            return `Ta en skärmdump`;
        default:
            return `Utför action: ${action.type}`;
    }
}

// Open test in new tab
function openTestTab() {
    if (!currentTest) {
        showToast('Inget test valt', 'error');
        return;
    }

    window.open(currentTest.url, '_blank');
    showToast('✓ Test-sida öppnad! Använd nu Claude for Chrome på den sidan.', 'success');
}

// Submit results
function submitResults() {
    if (!currentTest) {
        showToast('Inget test valt', 'error');
        return;
    }

    const resultsText = document.getElementById('results-input').value.trim();

    if (!resultsText) {
        showToast('Inga resultat att skicka', 'error');
        return;
    }

    // Try to parse as JSON, otherwise send as plain text
    let results;
    try {
        results = JSON.parse(resultsText);
    } catch {
        results = {
            rawText: resultsText,
            timestamp: new Date().toISOString()
        };
    }

    // Send via WebSocket
    if (ws && ws.readyState === WebSocket.OPEN) {
        ws.send(JSON.stringify({
            type: 'test_results',
            testId: currentTest.testId,
            results: results
        }));

        showToast('Resultat skickade till Claude Code', 'success');

        // Clear input
        document.getElementById('results-input').value = '';

    } else {
        showToast('Ingen anslutning till server', 'error');
    }
}

// Mark test as completed
function markTestCompleted(testId) {
    const card = document.querySelector(`[data-test-id="${testId}"]`);
    if (card) {
        // Move to completed section
        const completedContainer = document.getElementById('completed-tests');
        const placeholder = completedContainer.querySelector('.placeholder');
        if (placeholder) {
            placeholder.remove();
        }

        card.querySelector('.test-badge').className = 'test-badge completed';
        card.querySelector('.test-badge').textContent = 'completed';

        completedContainer.insertBefore(card, completedContainer.firstChild);

        // Hide execution area if this was the current test
        if (currentTest && currentTest.testId === testId) {
            document.getElementById('execution-area').style.display = 'none';
            currentTest = null;
        }
    }
}

// Update connection status
function updateConnectionStatus(connected) {
    const indicator = document.getElementById('status-indicator');
    const text = document.getElementById('status-text');

    if (connected) {
        indicator.className = 'status connected';
        text.textContent = 'Ansluten';
    } else {
        indicator.className = 'status disconnected';
        text.textContent = 'Frånkopplad';
    }
}

// Check server health
function checkServerHealth() {
    fetch('http://localhost:3000/api/health')
        .then(res => res.json())
        .then(data => {
            document.getElementById('server-health').textContent =
                `✓ OK (Claude Code: ${data.connections.claudeCode ? '✓' : '✗'}, ` +
                `Extension: ${data.connections.extension ? '✓' : '✗'})`;
        })
        .catch(() => {
            document.getElementById('server-health').textContent = '✗ Server ej tillgänglig';
        });
}

// Show toast notification
function showToast(message, type = 'success') {
    const container = document.getElementById('toast-container');

    const toast = document.createElement('div');
    toast.className = `toast ${type}`;
    toast.textContent = message;

    container.appendChild(toast);

    // Auto remove after 5 seconds
    setTimeout(() => {
        toast.style.animation = 'slideIn 0.3s ease reverse';
        setTimeout(() => toast.remove(), 300);
    }, 5000);
}

// Expose functions globally for HTML onclick handlers
window.openTestTab = openTestTab;
window.submitResults = submitResults;
