require: slotfilling/slotFilling.sc
  module = sys.zb-common

theme: /

    state: Start
        q!: $regex</start>
        a: Привет!

    state: Date
        intent!: /Date
        q!: * (~дата / ~число / ~календарь) *
        script:
            var now = new Date($jsapi.currentTime());
            var dd = ('0' + now.getUTCDate()).slice(-2);
            var mm = ('0' + (now.getUTCMonth() + 1)).slice(-2);
            var yyyy = now.getUTCFullYear();
            $reactions.answer(dd + '.' + mm + '.' + yyyy);

    state: Week Day
        intent!: /Week Day
        q!: * (~неделя / ~день) *
        script:
            var now = new Date($jsapi.currentTime());
            var days = ['Sunday', 'Monday', 'Tuesday', 'Wednesday', 'Thursday', 'Friday', 'Saturday'];
            $reactions.answer(days[now.getUTCDay()]);

    state: NoMatch
        event!: noMatch
        a: Извините, я не понял ваш запрос.
