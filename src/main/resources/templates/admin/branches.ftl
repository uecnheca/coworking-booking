<#import "../layout.ftl" as layout>
<@layout.layout title="Управление филиалами">

<div class="row">
    <div class="col-4">
        <div class="card">
            <div class="card-title">Добавить филиал</div>
            <div class="divider"></div>
            <form method="post" action="/admin/branches/create">
                <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
                <div class="form-group">
                    <label class="label">Название</label>
                    <input type="text" name="name" class="input" required>
                </div>
                <div class="form-group">
                    <label class="label">Адрес</label>
                    <input type="text" name="address" class="input" required>
                </div>
                <div class="form-group">
                    <label class="label">Телефон</label>
                    <input type="text" name="phone" class="input" required>
                </div>
                <div class="form-group">
                    <label class="label">Описание</label>
                    <textarea name="description" class="textarea" rows="3"></textarea>
                </div>
                <button type="submit" class="btn btn-primary w-100">Создать</button>
            </form>
        </div>
    </div>

    <div class="col-8">
        <div class="card">
            <div class="card-title">Список филиалов</div>
            <div class="divider"></div>
            <table class="table">
                <thead>
                <tr><th>Название</th><th>Адрес</th><th>Телефон</th><th>Действия</th></tr>
                </thead>
                <tbody>
                <#list branches as branch>
                <tr>
                    <td>${branch.name}</td>
                    <td>${branch.address}</td>
                    <td>${branch.phone}</td>
                    <td>
                        <form method="post" action="/admin/branches/delete/${branch.id}" style="display:inline" onsubmit="return confirm('Удалить?')">
                            <button type="submit" class="btn btn-danger btn-sm">Удалить</button>
                        </form>
                    </td>
                </tr>
                </#list>
                </tbody>
            </table>
        </div>
    </div>
</div>

</@layout.layout>