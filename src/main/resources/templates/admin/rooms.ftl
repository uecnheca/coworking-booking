<#import "../layout.ftl" as layout>
<@layout.layout title="Управление комнатами">

<div class="row">
    <div class="col-4">
        <div class="card">
            <div class="card-title">Добавить комнату</div>
            <div class="divider"></div>
            <form method="post" action="/admin/rooms/create">
                <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
                <div class="form-group">
                    <label class="label">Название</label>
                    <input type="text" name="name" class="input" required>
                </div>
                <div class="form-group">
                    <label class="label">Вместимость</label>
                    <input type="number" name="capacity" class="input" required>
                </div>
                <div class="form-group">
                    <label class="label">Цена за час</label>
                    <input type="number" step="0.01" name="pricePerHour" class="input" required>
                </div>
                <div class="form-group">
                    <label class="label">Филиал</label>
                    <select name="branchId" class="select" required>
                        <#list branches as branch>
                        <option value="${branch.id}">${branch.name}</option>
                    </#list>
                    </select>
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
            <div class="card-title">Список комнат</div>
            <div class="divider"></div>
            <table class="table">
                <thead>
                <tr><th>Название</th><th>Филиал</th><th>Вместимость</th><th>Цена</th><th>Действия</th></tr>
                </thead>
                <tbody>
                <#list rooms as room>
                <tr>
                    <td>${room.name}</td>
                    <td>${room.branch.name}</td>
                    <td>${room.capacity}</td>
                    <td>${room.pricePerHour} ₽</td>
                    <td>
                        <a href="/admin/rooms/${room.id}/slots" class="btn btn-primary btn-sm">Слоты</a>
                        <form method="post" action="/admin/rooms/delete/${room.id}" style="display:inline" onsubmit="return confirm('Удалить?')">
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