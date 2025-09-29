document.addEventListener('DOMContentLoaded', function() {
    const sidebar = document.getElementById('sidebar');
    const menuIcon = document.createElement('div');
    menuIcon.classList.add('menu-icon');
    menuIcon.innerHTML = '&#9776;'; // Code de l'icône de menu (☰)
    document.body.appendChild(menuIcon);

    menuIcon.addEventListener('click', function() {
        sidebar.classList.toggle('open');
    });

    sidebar.addEventListener('click', function() {
        sidebar.classList.remove('open');
    });

});