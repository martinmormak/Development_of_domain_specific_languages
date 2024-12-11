import './style.css'

init();

function init() {
    const appDiv = document.getElementById('app');

    appDiv.innerHTML = `
        <header>
            <h1>Dialog ChatBot</h1>
        </header>
        <main>
            <p>Welcome! You can start a dialog here...</p>
            <button class="button">New dialog</button>
        </main>
    `;
}
