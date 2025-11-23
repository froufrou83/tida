(function () {
    var styles = ['default', 'red', 'lime'];

    var container = document.getElementById('styleSwitcher');
    if (!container) return;

    var ul = document.createElement('ul');

    styles.forEach(function (style) {
        var li = document.createElement('li');
        var btn = document.createElement('button');
        btn.setAttribute('data-style', style);
        btn.textContent = style.charAt(0).toUpperCase() + style.slice(1);

        btn.addEventListener('click', function (e) {
            e.preventDefault();
            setActiveStyle(style);
        });

        li.appendChild(btn);
        ul.appendChild(li);
    });

    container.appendChild(ul);

    function setActiveStyle(styleName) {
        var link = document.getElementById('theme-style');
        if (link) {
            link.href = 'styles/' + styleName + '.css';
        }
    }

    window.setActiveStyle = setActiveStyle;
})();
