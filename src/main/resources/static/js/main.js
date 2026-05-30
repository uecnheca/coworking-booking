document.addEventListener('DOMContentLoaded', function() {
    var toggle = document.getElementById('menuToggle');
    if (toggle) {
        toggle.addEventListener('click', function() {
            var nav = document.getElementById('mainNav');
            nav.classList.toggle('show');
        });
    }

    setTimeout(function() {
        var alerts = document.querySelectorAll('.alert');
        alerts.forEach(function(alert) {
            alert.style.display = 'none';
        });
    }, 5000);
});

function loadSlots(roomId, date) {
    if (!date) return;

    fetch('/api/timeslots/available?roomId=' + roomId + '&date=' + date)
        .then(function(response) {
            return response.json();
        })
        .then(function(slots) {
            var container = document.getElementById('slotsContainer');
            if (!container) return;

            if (slots.length === 0) {
                container.innerHTML = '<div class="alert">Нет свободных слотов на эту дату</div>';
                return;
            }

            var html = '<div class="slots">';
            for (var i = 0; i < slots.length; i++) {
                var slot = slots[i];
                html += '<div class="slot">' +
                    '<form method="post" action="/bookings/create">' +
                    '<input type="hidden" name="slotId" value="' + slot.id + '">' +
                    '<button type="submit" class="slot-btn">' + slot.startTime + ' - ' + slot.endTime + '</button>' +
                    '</form>' +
                    '</div>';
            }
            html += '</div>';
            container.innerHTML = html;
        })
        .catch(function(error) {
            console.error('Ошибка:', error);
            var container = document.getElementById('slotsContainer');
            if (container) {
                container.innerHTML = '<div class="alert alert-error">Ошибка загрузки слотов</div>';
            }
        });
}