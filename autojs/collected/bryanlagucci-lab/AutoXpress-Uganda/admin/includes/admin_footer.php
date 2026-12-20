    </div><!-- END .p-4 -->
</div><!-- END .main-content -->

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

<!-- TinyMCE WYSIWYG (for content editing pages) -->
<script src="https://cdn.jsdelivr.net/npm/tinymce@6/tinymce.min.js"></script>

<script>
// ---- Dark Mode Toggle ----
document.getElementById('darkModeToggle')?.addEventListener('click', function() {
    const html = document.documentElement;
    const isDark = html.getAttribute('data-bs-theme') === 'dark';
    const newTheme = isDark ? 'light' : 'dark';
    html.setAttribute('data-bs-theme', newTheme);
    document.cookie = `dark_mode=${!isDark};path=/;max-age=31536000`;
    const icon = this.querySelector('i');
    icon.className = 'bi bi-' + (isDark ? 'moon' : 'sun');
});

// ---- Sidebar Toggle (mobile) ----
document.getElementById('sidebarToggle')?.addEventListener('click', function() {
    document.getElementById('adminSidebar').classList.toggle('show');
});

// ---- Close sidebar on outside click (mobile) ----
document.addEventListener('click', function(e) {
    const sidebar = document.getElementById('adminSidebar');
    const toggle = document.getElementById('sidebarToggle');
    if (window.innerWidth < 768 && sidebar.classList.contains('show')) {
        if (!sidebar.contains(e.target) && e.target !== toggle && !toggle?.contains(e.target)) {
            sidebar.classList.remove('show');
        }
    }
});

// ---- Image Preview ----
function previewImage(input, previewId) {
    if (input.files && input.files[0]) {
        const reader = new FileReader();
        reader.onload = function(e) {
            const preview = document.getElementById(previewId);
            if (preview) {
                preview.src = e.target.result;
                preview.style.display = 'block';
            }
        };
        reader.readAsDataURL(input.files[0]);
    }
}

// ---- Auto-dismiss alerts ----
setTimeout(() => {
    document.querySelectorAll('.alert.alert-success').forEach(el => {
        el.style.transition = 'opacity 0.5s';
        el.style.opacity = '0';
        setTimeout(() => el.remove(), 500);
    });
}, 4000);

// ---- Initialize TinyMCE on .wysiwyg textareas ----
if (document.querySelector('.wysiwyg')) {
    tinymce.init({
        selector: '.wysiwyg',
        base_url: 'https://cdn.jsdelivr.net/npm/tinymce@6',
        suffix: '.min',
        plugins: 'lists link image table code wordcount autolink',
        toolbar: [
            'undo redo | formatselect | bold italic underline strikethrough',
            'alignleft aligncenter alignright | bullist numlist | outdent indent | link image | table | code'
        ],
        menubar: 'edit view insert format table',
        height: 400,
        skin: document.documentElement.getAttribute('data-bs-theme') === 'dark' ? 'oxide-dark' : 'oxide',
        content_css: document.documentElement.getAttribute('data-bs-theme') === 'dark' ? 'dark' : 'default',
        promotion: false,
        branding: false,
        resize: true,
        statusbar: true,
        setup: function(editor) {
            editor.on('change', function() {
                editor.save();
            });
        }
    });
}

// ---- Confirm delete ----
document.querySelectorAll('[data-confirm]').forEach(btn => {
    btn.addEventListener('click', function(e) {
        if (!confirm(this.getAttribute('data-confirm') || 'Are you sure you want to delete this?')) {
            e.preventDefault();
        }
    });
});
</script>

</body>
</html>
