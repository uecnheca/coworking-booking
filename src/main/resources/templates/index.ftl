<#import "layout.ftl" as layout>
<@layout.layout title="Главная">

<h1>Наши филиалы</h1>
<div class="divider"></div>

<div class="row">
    <#list branches as branch>
    <div class="col-4">
        <div class="card">
            <div class="card-title">${branch.name}</div>
            <div class="card-text">
                <p>${branch.address}</p>
                <p>${branch.phone}</p>
                <p>${branch.description!}</p>
            </div>
            <a href="/branches/${branch.id}" class="btn btn-primary">Подробнее</a>
        </div>
    </div>
</#list>
</div>

</@layout.layout>