fetch('/api/hello?name=Ayesh')
  .then(r => r.text())
  .then(t => document.getElementById('msg').textContent = t);
