<header class="header">
    <div class="container header-inner">
        <a href="/" class="logo">
            <span class="logo-icon">■</span> WorkSpace
        </a>

        <button class="menu-toggle" id="menuToggle">☰</button>

        <nav class="nav" id="mainNav">
            <a href="/" class="nav-link">Главная</a>

            <#if user??>
            <#if user.roles?has_content && user.roles[0] == "ADMIN">
            <div class="nav-dropdown">
                <span class="nav-link dropdown-toggle">Админ</span>
                <div class="dropdown-menu">
                    <a href="/admin/branches" class="dropdown-item">Филиалы</a>
                    <a href="/admin/rooms" class="dropdown-item">Комнаты</a>
                    <a href="/admin/bookings" class="dropdown-item">Бронирования</a>
                </div>
            </div>
        </#if>
        <a href="/profile" class="nav-link">Профиль</a>
        <a href="/logout" class="nav-link">Выход</a>
        <#else>
        <a href="/login" class="nav-link">Вход</a>
        <a href="/register" class="nav-link">Регистрация</a>
    </#if>
    </nav>
    </div>
</header>