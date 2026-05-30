<#import "layout.ftl" as layout>
<@layout.layout title="Профиль">

<div class="row">
    <div class="col-4">
        <div class="card">
            <div class="card-title">Мои данные</div>
            <div class="divider"></div>
            <p><strong>Имя:</strong> ${user.firstName} ${user.lastName}</p>
            <p><strong>Email:</strong> ${user.email}</p>
            <p><strong>Телефон:</strong> ${user.phone}</p>
        </div>
    </div>

    <div class="col-8">
        <div class="card">
            <div class="card-title">Мои бронирования</div>
            <div class="divider"></div>

            <#if bookings?has_content>
            <table class="table">
                <thead>
                <tr>
                    <th>Филиал</th>
                    <th>Комната</th>
                    <th>Дата</th>
                    <th>Время</th>
                    <th>Статус</th>
                    <th></th>
                </tr>
                </thead>
                <tbody>
                <#list bookings as booking>
                <tr>
                    <td>${booking.branchName!}</td>
                    <td>${booking.roomName!}</td>
                    <td>${booking.date!}</td>
                    <td>${booking.startTime!} - ${booking.endTime!}</td>
                    <td><span class="badge"><#if booking.status == "ACTIVE">Активно<#else>Отменено</#if></span></td>
                    <td>
                        <#if booking.status == "ACTIVE">
                        <form method="post" action="/bookings/cancel/${booking.id}" onsubmit="return confirm('Отменить бронирование?')">
                            <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
                            <button type="submit" class="btn btn-danger btn-sm">Отменить</button>
                        </form>
                    </#if>
                    </td>
                </tr>
                </#list>
                </tbody>
            </table>
            <#else>
            <p class="card-text">У вас пока нет бронирований</p>
        </#if>
    </div>
</div>
</div>

</@layout.layout>