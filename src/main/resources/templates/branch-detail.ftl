<#import "layout.ftl" as layout>
<@layout.layout title="${branch.name}">

<div class="card">
    <div class="card-title">${branch.name}</div>
    <div class="card-text">
        <p><strong>Адрес:</strong> ${branch.address}</p>
        <p><strong>Телефон:</strong> ${branch.phone}</p>
        <p><strong>Описание:</strong> ${branch.description!}</p>
    </div>
</div>

<div class="divider"></div>

<h3>Коворкинги в этом филиале</h3>
<div class="divider"></div>

<div class="row">
    <#if branch.rooms?has_content>
    <#list branch.rooms as room>
    <div class="col-4">
        <div class="card">
            <div class="card-title">${room.name}</div>
            <div class="card-text">
                <p>Вместимость: ${room.capacity} чел.</p>
                <p>Цена: ${room.pricePerHour} ₽/час</p>
                <p>${room.description!}</p>
            </div>
            <a href="/rooms/${room.id}" class="btn btn-primary">Подробнее</a>
        </div>
    </div>
</#list>
<#else>
<div class="alert">В этом филиале пока нет комнат</div>
</#if>
</div>

</@layout.layout>