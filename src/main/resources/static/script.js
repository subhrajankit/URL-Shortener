
const form = document.getElementById('urlForm');
const resultDiv = document.getElementById('result');


form.addEventListener('submit', function(e) {
    e.preventDefault(); // prevent page reload

    const longUrl = document.getElementById('longUrl').value;


    fetch('/shorten', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/x-www-form-urlencoded',
        },
        body: 'longUrl=' + encodeURIComponent(longUrl)
    })
    .then(response => response.text())
    .then(shortUrl => {
       
        resultDiv.innerHTML = `Short URL: <a href="${shortUrl}" target="_blank">${shortUrl}</a>`;
    })
    .catch(error => {
        resultDiv.textContent = 'Error shortening URL';
        console.error(error);
    });
});
