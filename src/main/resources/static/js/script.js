// --- Theme Toggle Logic ---
const themeBtn = document.getElementById('themeBtn');
const currentTheme = localStorage.getItem('theme') || 'light';

// Function to update the toggle icon based on theme
const updateIcon = (theme) => {
    themeBtn.innerText = theme === 'light' ? '🌙' : '☀️';
};

// Set initial theme state
document.documentElement.setAttribute('data-theme', currentTheme);
updateIcon(currentTheme);

themeBtn.addEventListener('click', () => {
    let theme = document.documentElement.getAttribute('data-theme');
    let newTheme = theme === 'light' ? 'dark' : 'light';

    document.documentElement.setAttribute('data-theme', newTheme);
    localStorage.setItem('theme', newTheme);
    updateIcon(newTheme);
});

// --- URL Shortener & Scraper Logic ---
async function hugLink() {
    const urlInput = document.getElementById('urlInput');
    const url = urlInput.value;

    if(!url) return alert("Please paste a URL");

    try {
        // Pointing to the explicit backend port to avoid mismatch with IntelliJ preview
        const response = await fetch('http://localhost:8080/api/hug', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ targetUrl: url })
        });

        if (!response.ok) throw new Error("Failed to process request");

        const data = await response.json();

        // 1. Show the result container
        document.getElementById('result').style.display = 'block';

        // 2. Set Metadata Text
        document.getElementById('resTitle').innerText = data.title;
        document.getElementById('resDesc').innerText = data.description;

        // 3. Set Short Link and Link Action
        const shortLinkAnchor = document.getElementById('resShortUrl');
        if (shortLinkAnchor) {
            shortLinkAnchor.href = data.shortUrl;
            shortLinkAnchor.innerText = data.shortUrl;
        }

        // 4. Set Image (fallback to placeholder if missing)
        document.getElementById('resImg').src = data.ogImage || 'https://via.placeholder.com/400x200?text=No+Image+Found';

    } catch (error) {
        console.error("Error hugging link:", error);
        alert("Something went wrong. Ensure the backend is running at http://localhost:8080");
    }
}