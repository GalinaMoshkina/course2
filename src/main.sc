require: slotfilling/slotFilling.sc
  module = sys.zb-common

theme: /

    state: Start
        q!: $regex</start>
        a: Привет! Спросите у меня текущую дату или день недели.

    state: Date
        intent!: /Date
        q!: * (дат* / числ* / сегодняшн* числ* / какое сегодня числ* / какая сегодня дат* / сегодняшн* дат* / текущ* дат*) *
        script:
            var now = new Date($jsapi.currentTime());
            var dd = String(now.getUTCDate()).padStart(2, '0');
            var mm = String(now.getUTCMonth() + 1).padStart(2, '0');
            var yyyy = now.getUTCFullYear();
            $reactions.answer(dd + '.' + mm + '.' + yyyy);

    state: Week Day
        intent!: /Week Day
        q!: * (ден* недел* / какой сегодня ден* / который сегодня ден* / что за ден* недел* / сегодня понедельник / сегодня вторник / сегодня среда / сегодня четверг / сегодня пятница / сегодня суббота / сегодня воскресенье) *
        script:
            var now = new Date($jsapi.currentTime());
            var days = ['Sunday', 'Monday', 'Tuesday', 'Wednesday', 'Thursday', 'Friday', 'Saturday'];
            $reactions.answer(days[now.getUTCDay()]);

    state: NoMatch
        event!: noMatch
        a: Извините, я не понял ваш запрос.
