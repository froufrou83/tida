QUnit.module('Workspaces', function () {
    QUnit.test('Basic nodes exist', function (assert) {
        var nav = document.getElementById('workspaceNav');
        var content = document.getElementById('content');

        assert.ok(nav, 'Navigation node exists');
        assert.ok(content, 'Content node exists');

        var buttons = nav.querySelectorAll('a[data-sohbtn="workspace"]');
        assert.equal(buttons.length, 3, 'There are 3 workspace buttons initially (1, 2, +)');
    });

    QUnit.test('New nodes exist after creation', function (assert) {
        var plusBtn = document.querySelector('a[data-sohno="new"]');

        var initialButtons = document.querySelectorAll('a[data-sohbtn="workspace"]').length;

        plusBtn.click();

        var newButtonsCount = document.querySelectorAll('a[data-sohbtn="workspace"]').length;
        assert.equal(newButtonsCount, initialButtons + 1, 'Number of buttons increased by 1');

        var newBtn = document.querySelector('a[data-sohno="3"]');
        assert.ok(newBtn, 'New button for workspace 3 exists');
        assert.equal(newBtn.getAttribute('href'), '#w3', 'New button href is correct');

        var newSection = document.querySelector('section[data-sohno="3"]');
        assert.ok(newSection, 'New section for workspace 3 exists');
        assert.equal(newSection.textContent, 'Body #3', 'New section content is correct');
    });
});

QUnit.module('StyleSwitcher', function () {
    QUnit.test('Menu creation', function (assert) {
        var switcher = document.getElementById('styleSwitcher');
        assert.ok(switcher, 'Style switcher container exists');

        var buttons = switcher.querySelectorAll('button');
        assert.equal(buttons.length, 3, 'There are 3 style buttons');
    });

    QUnit.test('Style switching', function (assert) {
        var link = document.getElementById('theme-style');
        assert.ok(link, 'Link tag exists');

        setActiveStyle('red');
        assert.ok(link.href.indexOf('styles/red.css') !== -1, 'Href set to red.css');

        setActiveStyle('lime');
        assert.ok(link.href.indexOf('styles/lime.css') !== -1, 'Href set to lime.css');

        setActiveStyle('default');
        assert.ok(link.href.indexOf('styles/default.css') !== -1, 'Href set to default.css');
    });
});
