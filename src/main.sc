require: slotfilling/slotFilling.sc
  module = sys.zb-common

theme: /

    state: Start
        q!: $regex</start>
        a: Привет!

    state: Date
        q!: * (дата / дату / даты / дате / число / числа / числе / date) *
        script:
            var now = new Date($jsapi.currentTime());
            var dd = ('0' + now.getUTCDate()).slice(-2);
            var mm = ('0' + (now.getUTCMonth() + 1)).slice(-2);
            var yyyy = now.getUTCFullYear();
            $session.res = dd + '.' + mm + '.' + yyyy;
        a: {{$session.res}}

    state: WeekDay
        q!: * (неделя / недели / неделю / неделе / день / дня / днем / понедельник / вторник / среда / четверг / пятница / суббота / воскресенье) *
        script:
            var now = new Date($jsapi.currentTime());
            var days = ['Воскресенье', 'Понедельник', 'Вторник', 'Среда', 'Четверг', 'Пятница', 'Суббота'];
            $session.res = days[now.getUTCDay()];
        a: {{$session.res}}

    state: NoMatch
        event!: noMatch
        a: Извините, я не понял ваш запрос.
