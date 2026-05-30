<#import "../layout.ftl" as layout>
<@layout.layout title="Управление слотами">

<div class="card">
    <div class="card-title">Слоты для комнаты: ${room.name}</div>
    <div class="divider"></div>

    <div class="row">
        <div class="col-4">
            <div class="card">
                <div class="card-title">Добавить слот</div>

                <#if errors??>
                <#list errors as error>
                <div class="alert alert-error">${error.defaultMessage}</div>
            </#list>
        </#if>

        <form method="post" action="/admin/slots/create">
            <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
            <input type="hidden" name="roomId" value="${room.id}">

            <div class="form-group">
                <label class="label">Дата</label>
                <input type="date" name="date" class="input" required>
            </div>
            <div class="form-group">
                <label class="label">Время начала</label>
                <input type="time" name="startTime" class="input" required>
            </div>
            <div class="form-group">
                <label class="label">Время окончания</label>
                <input type="time" name="endTime" class="input" required>
            </div>
            <button type="submit" class="btn btn-primary w-100">Создать</button>
        </form>
    </div>
</div>

<div class="col-8">
    <div class="card">
        <div class="card-title">Список слотов</div>
        <table class="table">
            <thead>
            <tr>
                <th>Дата</th>
                <th>Время начала</th>
                <th>Время окончания</th>
                <th>Статус</th>
                <th>Действия</th>
            </tr>
            </thead>
            <tbody>
            <#if slots?has_content>
            <#list slots as slot>
            <#assign isBooked = (slot.booking?? && slot.booking.status == "ACTIVE")>
            <tr>
                <td>${slot.date}</td>
                <td>${slot.startTime}</td>
                <td>${slot.endTime}</td>
                <td>
                                    <span class="badge ${isBooked?then('badge-danger', 'badge-success')}">
                                        <#if isBooked>Занято<#else>Свободно</#if>
                    </span>
                </td>
                <td>
                    <#if !isBooked>
                    <form method="post" action="/admin/slots/delete/${slot.id}" onsubmit="return confirm('Удалить слот?')">
                        <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
                        <button type="submit" class="btn btn-danger btn-sm">Удалить</button>
                    </form>
                </#if>
                </td>
            </tr>
            </#list>
            <#else>
            <tr><td colspan="5">Нет слотов</td></tr>
        </#if>
        </tbody>
        </table>
    </div>
</div>
</div>
</div>

</@layout.layout>