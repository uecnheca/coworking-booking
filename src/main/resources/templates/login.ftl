<#import "layout.ftl" as layout>
<@layout.layout title="Вход">

<div style="max-width: 400px; margin: 0 auto;">
    <div class="card">
        <div class="card-title">Вход в систему</div>
        <div class="divider"></div>

        <form method="post" action="/login">
            <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
            <div class="form-group">
                <label class="label">Email</label>
                <input type="email" name="username" class="input" required>
            </div>

            <div class="form-group">
                <label class="label">Пароль</label>
                <input type="password" name="password" class="input" required>
            </div>

            <button type="submit" class="btn btn-primary" style="width: 100%;">Войти</button>
        </form>

        <div class="divider"></div>
        <p style="text-align: center;">
            Нет аккаунта? <a href="/register">Зарегистрироваться</a>
        </p>
    </div>
</div>

</@layout.layout>