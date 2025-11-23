(function () {
    document.addEventListener('click', function (e) {
        var nav = document.getElementById('workspaceNav');
        if (!nav) return;

        var target = e.target;
        if (target.tagName === 'A' && target.hasAttribute('data-sohbtn')) {
            if (!nav.contains(target)) return;

            var sohno = target.getAttribute('data-sohno');

            if (sohno === 'new') {
                e.preventDefault();
                createNewWorkspace();
            } else {
                console.log("Clicked workspace " + sohno);
            }
        }
    });

    function createNewWorkspace() {
        var nav = document.getElementById('workspaceNav');
        var content = document.getElementById('content');
        if (!nav || !content) return;

        var existingButtons = nav.querySelectorAll('a[data-sohbtn="workspace"]:not([data-sohno="new"])');
        var nextNum = existingButtons.length + 1;

        var newBtn = document.createElement('a');
        newBtn.href = '#w' + nextNum;
        newBtn.setAttribute('data-sohbtn', 'workspace');
        newBtn.setAttribute('data-sohgroup', 'workspace');
        newBtn.setAttribute('data-sohno', nextNum);
        newBtn.textContent = nextNum;

        var plusBtn = nav.querySelector('a[data-sohno="new"]');
        if (plusBtn) {
            nav.insertBefore(newBtn, plusBtn);
        } else {
            nav.appendChild(newBtn);
        }

        var newSection = document.createElement('section');
        newSection.setAttribute('data-sohcanv', 'workspace');
        newSection.setAttribute('data-sohgroup', 'workspace');
        newSection.setAttribute('data-sohno', nextNum);
        newSection.textContent = 'Body #' + nextNum;

        content.appendChild(newSection);

        return {
            button: newBtn,
            section: newSection
        };
    }

    window.createNewWorkspace = createNewWorkspace;

})();
