<#import "../layout.ftl" as layout>
<@layout.layout title="Все бронирования">

<div class="card">
    <div class="card-body">
        <h3>Все бронирования</h3>
        <div class="divider"></div>

        <#if bookings?has_content>
        <div class="table-responsive">
            <table class="table">
                <thead>
                <tr>
                    <th>Пользователь</th>
                    <th>Филиал</th>
                    <th>Комната</th>
                    <th>Дата</th>
                    <th>Время</th>
                    <th>Статус</th>
                </tr>
                </thead>
                <tbody>
                <#list bookings as booking>
                <tr>
                    <td>${booking.userFullName!}</td>
                    <td>${booking.branchName!}</td>
                    <td>${booking.roomName!}</td>
                    <td>${booking.date!}</td>
                    <td>${booking.startTime!} - ${booking.endTime!}</td>
                    <td>
                                    <span class="badge">
                                        <#if booking.status == "ACTIVE">Активно<#else>Отменено</#if>
                        </span>
                    </td>
                </tr>
                </#list>
                </tbody>
            </table>
        </div>
        <#else>
        <p class="text-muted">Нет бронирований</p>
    </#if>
</div>
</div>

</@layout.layout>