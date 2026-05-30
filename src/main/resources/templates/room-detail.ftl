<#import "layout.ftl" as layout>
<@layout.layout title="${room.name}">

<div class="card">
    <div class="card-title">${room.name}</div>
    <div class="card-text">
        <p><strong>Вместимость:</strong> ${room.capacity} человек</p>
        <p><strong>Цена:</strong> ${room.pricePerHour} ₽/час
            <#if priceUsd?? && priceUsd != 0>
            (~ ${priceUsd} USD)
        </#if>
        </p>
        <p><strong>Филиал:</strong> ${room.branchName!}</p>
        <p><strong>Описание:</strong> ${room.description!}</p>
    </div>
</div>

<div class="divider"></div>

<div class="card">
    <div class="card-title">Выберите дату</div>
    <div class="form-group">
        <input type="date" id="dateInput" class="input" style="width: auto; display: inline-block;">
        <button type="button" id="showSlotsBtn" class="btn btn-primary">Показать слоты</button>
    </div>
    <div id="slotsContainer" style="margin-top: 20px;"></div>
</div>

<script>
    document.addEventListener('DOMContentLoaded', function() {
        console.log('Страница загружена');

        var roomId = ${room.id};
        var dateInput = document.getElementById('dateInput');
        var showBtn = document.getElementById('showSlotsBtn');
        var slotsContainer = document.getElementById('slotsContainer');

        var today = new Date().toISOString().split('T')[0];
        dateInput.min = today;

        showBtn.onclick = function() {
            console.log('Кнопка нажата!');

            var date = dateInput.value;
            if (!date) {
                slotsContainer.innerHTML = '<div class="alert alert-error">Выберите дату</div>';
                return;
            }

            slotsContainer.innerHTML = '<div class="alert">Загрузка...</div>';

            var url = '/api/timeslots/available?roomId=' + roomId + '&date=' + date;
            console.log('Запрос:', url);

            fetch(url)
                .then(function(response) {
                    console.log('Ответ получен, статус:', response.status);
                    return response.json();
                })
                .then(function(slots) {
                    console.log('Слоты:', slots);

                    if (!slots || slots.length === 0) {
                        slotsContainer.innerHTML = '<div class="alert">Нет свободных слотов</div>';
                        return;
                    }

                    var html = '<div class="slots">';
                    for (var i = 0; i < slots.length; i++) {
                        var slot = slots[i];
                        html += '<div class="slot">' +
                            '<form method="post" action="/bookings/create">' +
                            '<input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>' +
                            '<input type="hidden" name="slotId" value="' + slot.id + '">' +
                            '<button type="submit" class="slot-btn">' + slot.startTime + ' - ' + slot.endTime + '</button>' +
                            '</form>' +
                            '</div>';
                    }
                    html += '</div>';
                    slotsContainer.innerHTML = html;
                })
                .catch(function(error) {
                    console.error('Ошибка:', error);
                    slotsContainer.innerHTML = '<div class="alert alert-error">Ошибка: ' + error + '</div>';
                });
        };
    });
</script>

</@layout.layout>