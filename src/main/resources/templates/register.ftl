<#import "layout.ftl" as layout>
<@layout.layout title="Регистрация">

<div style="max-width: 500px; margin: 0 auto;">
    <div class="card">
        <div class="card-title">Регистрация</div>
        <div class="divider"></div>

        <form method="post" action="/register">
            <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
            <div class="row">
                <div class="col-6">
                    <div class="form-group">
                        <label class="label">Имя</label>
                        <input type="text" name="firstName" class="input" value="${(registerForm.firstName)!}" required>
                    </div>
                </div>
                <div class="col-6">
                    <div class="form-group">
                        <label class="label">Фамилия</label>
                        <input type="text" name="lastName" class="input" value="${(registerForm.lastName)!}" required>
                    </div>
                </div>
            </div>

            <div class="form-group">
                <label class="label">Email</label>
                <input type="email" name="email" class="input" value="${(registerForm.email)!}" required>
            </div>

            <div class="form-group">
                <label class="label">Телефон</label>
                <input type="tel" name="phone" class="input" value="${(registerForm.phone)!}" required>
            </div>

            <div class="form-group">
                <label class="label">Пароль</label>
                <input type="password" name="password" class="input" required>
            </div>

            <div class="form-group">
                <label class="label">Подтвердите пароль</label>
                <input type="password" name="confirmPassword" class="input" required>
            </div>

            <button type="submit" class="btn btn-primary" style="width: 100%;">Зарегистрироваться</button>
        </form>

        <div class="divider"></div>
        <p style="text-align: center;">
            Уже есть аккаунт? <a href="/login">Войти</a>
        </p>
    </div>
</div>

</@layout.layout>