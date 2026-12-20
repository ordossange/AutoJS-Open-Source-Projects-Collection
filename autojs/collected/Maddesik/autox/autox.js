// ==UserScript==
// @name         MADD - Auto X SI|NI
// @description  Auto-X dla SI i NI
// @version      2.0
// @author       Maddesik
// @match        https://*.margonem.pl/
// @exclude      http*://margonem.*/*
// @exclude      http*://www.margonem.*/*
// @exclude      http*://new.margonem.*/*
// @exclude      http*://forum.margonem.*/*
// @exclude      http*://commons.margonem.*/*
// @exclude      http*://dev-commons.margonem.*/*
// @grant        none
// ==/UserScript==
"use strict";
(function () {
    const {storage, emitter} = window.mdma;
    const charID = window.getCookie('mchar_id');
    const HEIGHT = 46;
    const WIDTH = 100;
    const LS_DATA = {
        pos: {x: undefined, y: undefined, height: HEIGHT, width: WIDTH},
        ["settings" + charID]: {}
    };
    const AUTOX_SETTINGS = {
        enabled: false,
        enabledBack: false,
        enabledWalk: false,
        enabledEscape: false,
        enabledFight: false,
        lvl: {min: 0, max: 500},
        posBack: {x: 0, y: 0}
    };
    const RELATION = {
        NONE: 1,
        FRIEND: 2,
        ENEMY: 3,
        CLAN: 4,
        CLAN_ALLY: 5,
        CLAN_ENEMY: 6,
        FRACTION_ALLY: 7,
        FRACTION_ENEMY: 8
    }

    let localStorageData = JSON.parse(localStorage.getItem('Auto-X'));

    if (!localStorageData || [HEIGHT, 118].includes(localStorage.pos?.height) || localStorageData.pos?.width !== WIDTH) {
        localStorageData = LS_DATA;
    }

    if (!localStorageData["settings" + charID] || Object.keys(localStorageData["settings" + charID]).length < 6) {
        localStorageData["settings" + charID] = AUTOX_SETTINGS;
    }

    let currentSettings = localStorageData["settings" + charID];
    let attackDist = [2, 3.85];
    let targets = null;
    let closestTarget = null;
    let lastGoToCall = null;
    let scrollId = null;

    function saveSettings() {
        localStorage.setItem('Auto-X', JSON.stringify(localStorageData));
    }

    saveSettings();

    function getItems() {
        if (window.mdma.interface === 'ni') return window.Engine.items.test().items;
        return window.g.item;
    }

    function getHeroData() {
        if (window.mdma.interface === 'ni') return window.Engine.hero;
        return window.hero;
    }

    function getMapData() {
        if (window.mdma.interface === "ni") return window.Engine.map.d;
        return window.map;
    }

    function getParty() {
        if (window.mdma.interface === "ni") return window.Engine?.party ? window.Engine.party?.getMembers() : window.Engine?.party;
        return window.g.party;
    }

    function getOthersArray() {
        if (window.mdma.interface === 'ni') return window.Engine.others.getDrawableList().map(other => other.d);
        return Object.keys(window.g.other).map(id => window.g.other[id]);
    }

    function checkEmotion(other) {
        if (window.mdma.interface === "ni") {
            let otherEmotion = window.Engine.others.getById(other.id).getOnSelfEmoList()[0]?.name;
            if (!otherEmotion) return true;
            else return !['battle', "pvpprotected"].includes(otherEmotion);
        }

        let otherSelector = document.querySelector(`#other${other.id}`);
        return !(otherSelector.querySelector('.emo-cointainer > .emo.emo-pvpprotected') || otherSelector.querySelector('.emo-cointainer > .emo.emo-battle'));
    }

    function notInBattle() {
        if (window.mdma.interface === 'ni') return window.Engine.battle.endBattle ? true : !window.Engine.battle.show;
        return !window.g.battle;
    }

    function getTargets() {
        targets = getOthersArray()
            .filter(other => [1, 3, 6].includes(other?.relation))
            .filter(other => currentSettings.lvl.max >= other.lvl && other.lvl >= currentSettings.lvl.min)
            .filter(other => checkEmotion(other))
            .filter(other => !getParty()?.[other.id]);
    }

    function getClosestTarget() {
        getTargets();

        if (!targets.length) {
            closestTarget = null;
            return;
        }

        closestTarget = targets[0];
        for (const other of targets) {
            if (Math.hypot(other.x - getHeroData().rx, other.y - getHeroData().ry) < Math.hypot(closestTarget.x - getHeroData().rx, closestTarget.y - getHeroData().ry)) {
                closestTarget = other;
            }
        }
    }

    function heroGoTo(x, y) {
        if (!currentSettings.enabledWalk) return;

        lastGoToCall ??= Date.now();
        let walkInterval = window.mdma.interface === "ni" ? 200 : 800;

        if (isNaN(x)) {
            window.message("Niepoprawny koordynat x");
            return;
        }
        if (isNaN(y)) {
            window.message("Niepoprawny koordynat y");
            return;
        }
        if (Date.now() - lastGoToCall < walkInterval + Math.random() * 100 || getHeroData().rx === x && getHeroData().ry === y) {
            return;
        }

        lastGoToCall = Date.now();

        if (window.mdma.interface === "ni") {
            return window.Engine.hero.autoGoTo({x: x, y: y});
        }
        return window.hero.searchPath(x, y);
    }
let lastAttackReq = 0; // Inicjalizacja zmiennej do przechowywania ostatniego ataku
function attackTarget() {
    if ((new Date() / 1000) - lastAttackReq < 0.3) return; // Sprawdzenie, czy minÄĹo 0.3 sekundy od ostatniego ataku
    window._g(`fight&a=attack&id=${closestTarget.id}`); // Atak na najbliĹźszy cel
    lastAttackReq = new Date() / 1000; // Zaktualizowanie czasu ostatniego ataku
}

    function setTrackInterval() {
        //let delay = window.mdma.interface === "si" ? window.g.delays.limit : window.Engine.idleJSON.defaultDiff;
        let delay = 50; // jakieÄšÂ za wolne te limitery margonemskie
        delay += 1;
        trackInterval = setInterval(track, delay);
    }

    function track() {
        if (!currentSettings.enabled || !notInBattle() || (getMapData().pvp !== 2 && getMapData().name !== "Polana ekwipunku")) {
            return;
        }

        getClosestTarget();
        if (!closestTarget) {
            if (!currentSettings.enabledBack) return;

            heroGoTo(currentSettings.posBack.x, currentSettings.posBack.y);
            return;
        }
        if (currentSettings.enabledWalk) {
            heroGoTo(closestTarget.x, closestTarget.y);
        }

        const distanceFromTarget = Math.hypot(closestTarget.x - getHeroData().rx, closestTarget.y - getHeroData().ry);
        if (distanceFromTarget <= attackDist[0]) {
            attackTarget();
        }
    }

    let trackInterval = null;

    function isItemOnCooldown(stat) {
        let now = Date.now() / 1000;
        let timeLimit = stat.match(/timelimit=\d+,(\d+)/)?.[1];

        if (!timeLimit) return false;

        return Math.ceil((parseInt(timeLimit) - now) / 60) > 0;
    }

    function initEscape() {
        for (const [id, data] of Object.entries(getItems())) {
            const {name, loc, stat} = data;
            if (loc !== "g" || !["Zwój teleportacji na Kwieciste Przejście", "Kamień teleportujący do Ithan"].includes(name)) {
                continue;
            }

            if (isItemOnCooldown(stat)) continue;

            scrollId = id;
            break;
        }

        if (!scrollId) {
            return;
        }

        emitter.once("f", (data) => {
            let battleEnd = data.move === -1;
            if (!battleEnd) return;
            emitter.emit("escape");

            scrollId ? window._g(`moveitem&st=1&id=${scrollId}`) : window.message("Nie posiadasz odpowiedniego zwoju do teleportacji");
            scrollId = null;
        });
    }

    function initAutoFight() {
        function fight() {
            if (notInBattle() || !currentSettings.enabledFight) {
                return;
            }
            window._g('fight&a=f', function () {
            });
        }

        emitter.after("f", (data) => {
            if (!data.init) return;
            fight();
        });

        fight();
    }

    function initHTML() {
        function createButton(id, title, key, clickCallback, textContext, wrapperId = "Auto-X-additional-wrapper") {
            const state = currentSettings[key];
            const button = document.createElement('button');
            button.id = 'Auto-X-' + id;
            button.title = state ? "WyĹÄcz " : "WĹÄcz " + title;
            if (textContext) button.textContent = textContext;
            else wrapperId = "Auto-X-default-wrapper";
            button.classList.add(`Auto-X-button`, `Auto-X-${state ? "ON" : "OFF"}`);
            button.addEventListener('click', clickCallback);
            document.getElementById(wrapperId).append(button);
            return button;
        }

        function createInput(id, value, inputType, wrapperId = "Auto-X-default-wrapper") {
            const input = document.createElement('input');
            input.id = 'Auto-X-input-' + id;
            input.type = "text";
            input.value = value;
            input.inputMode = "numeric";
            input.pattern = "[0-9]{3}-[0-9]{3}"
            input.maxLength = 7;
            input.classList.add('Auto-X-input');

            const key = Object.keys(currentSettings[inputType]);
            input.addEventListener('change', () => {
                const value = input.value.split('-');
                value.forEach(value => parseInt(value));
                if (value.length !== 2) {
                    window.message("Niepoprawna ilość argumentów!")
                    return;
                }
                if (isNaN(value[0]) || isNaN(value[1])) {
                    window.message(id === "lvl" ? "Niepoprawny przedział poziomowy!" : "Niepoprawne koordynaty!");
                    return;
                }
                currentSettings[inputType][key[0]] = parseInt(value[0]);
                currentSettings[inputType][key[1]] = parseInt(value[1]);
                saveSettings();
            });

            document.getElementById(wrapperId).append(input);
            return input;
        }

        function turn() {
            let button = document.getElementById('Auto-X-button');
            if (currentSettings.enabled) {
                currentSettings.enabled = false;
                buttonOff(button);
                clearInterval(trackInterval);
                return;
            }
            currentSettings.enabled = true;
            setTrackInterval();
            buttonOn(button);
        }

        function turnBack() {
            let buttonBack = document.getElementById('Auto-X-button-back');
            if (currentSettings.enabledBack) {
                currentSettings.enabledBack = false;
                buttonOff(buttonBack);
                return;
            }
            if (!currentSettings.enabledWalk) {
                window.message("Włącz chodzenie, aby wracać na koordynaty!")
                return;
            }
            currentSettings.enabledBack = true;
            buttonOn(buttonBack);
        }

        function turnWalk() {
            let buttonWalk = document.getElementById('Auto-X-button-walk');
            if (currentSettings.enabledWalk) {
                currentSettings.enabledWalk = false;
                buttonOff(buttonWalk);
                const buttonBack = document.getElementById('Auto-X-button-back');
                currentSettings.enabledBack = false;
                buttonOff(buttonBack);
                return;
            }
            currentSettings.enabledWalk = true;
            buttonOn(buttonWalk);
        }

        function turnEscape() {
            let buttonEscape = document.getElementById('Auto-X-button-escape');
            if (currentSettings.enabledEscape) {
                currentSettings.enabledEscape = false;
                buttonOff(buttonEscape);
                return;
            }
            if (notInBattle()) {
                window.message("Nie jesteś w walce");
                return;
            }

            initEscape();
            if (scrollId === null) {
                window.message("Nie posiadasz odpowiedniego zwoju do teleportacji");
                return;
            }

            currentSettings.enabledEscape = true;
            buttonOn(buttonEscape);
            emitter.once("escape", () => {
                currentSettings.enabledEscape = false;
                buttonOff(buttonEscape);
            });
        }

        function turnAutoFight() {
            let buttonFight = document.getElementById('Auto-X-button-fight');
            if (currentSettings.enabledFight) {
                currentSettings.enabledFight = false;
                buttonOff(buttonFight);
                return;
            }

            currentSettings.enabledFight = true;
            initAutoFight();
            buttonOn(buttonFight);
        }

        function buttonOff(buttonSelector) {
            if (!buttonSelector) return;
            buttonSelector.classList.add('Auto-X-OFF');
            buttonSelector.classList.remove('Auto-X-ON');
            saveSettings();
        }

        function buttonOn(buttonSelector) {
            if (!buttonSelector) return;
            buttonSelector.classList.add('Auto-X-ON');
            buttonSelector.classList.remove('Auto-X-OFF');
            saveSettings();
        }

        const main = document.createElement('div');
        main.setAttribute('id', 'Auto-X');
        main.style.left = localStorageData.pos.x;
        main.style.top = localStorageData.pos.y;
        main.style.height = localStorageData.pos.height + "px";

        let selector;
        if( window.mdma.interface === "ni" )selector = document.getElementsByClassName("stats-wrapper")[0]
        else selector = document.getElementById("stats");
        selector.append(main);

        const wrapper = document.createElement('span');
        wrapper.id = "Auto-X-wrapper";
        wrapper.style.height = localStorageData.pos.height + "px";
        main.append(wrapper);

        const defaultButtonsWrapper = document.createElement('span');
        defaultButtonsWrapper.id = "Auto-X-default-wrapper";
        wrapper.append(defaultButtonsWrapper);

        const additionalButtonsWrapper = document.createElement('span');
        additionalButtonsWrapper.id = "Auto-X-additional-wrapper";
        wrapper.append(additionalButtonsWrapper);

        const arrow = document.createElement('div');
        arrow.id = 'Auto-X-arrow';
        arrow.addEventListener('click', () => {
            const height = main.style.height === "46px" ? "118px" : "46px"
            wrapper.style.height = height;
            main.style.height = height;
            localStorageData.pos.height = parseInt(height);
            saveSettings();
        });
        main.append(arrow);

        createButton("button", 'Auto-X', "enabled", turn, "", "Auto-X");
        const {min, max} = currentSettings.lvl;
        createInput('lvl', min + "-" + max, "lvl");
        createButton("button-back", 'wracanie na koordynaty', "enabledBack", turnBack, "", "Auto-X");
        const {x, y} = currentSettings.posBack;
        createInput('back', x + "-" + y, "posBack");
        createButton("button-walk", 'chodzenie w Auto-X (koliduje z anty botem!)', "enabledWalk", turnWalk, "CHODZENIE");
        createButton('button-escape', 'uciekanie', "enabledEscape", turnEscape, "UCIECZKA");
        createButton('button-fight', 'automatyczna szybka walka', "enabledFight", turnAutoFight, "S. WALKA");

const style = document.createElement('style');
style.innerHTML = "#Auto-X-wrapper{position:fixed;display:block;width:100px;transition:height 0.5s ease-in-out !important;max-height:300px;overflow-y:hidden;}#Auto-X{transition:height 0.5s ease-in-out !important;position:fixed;display:block;padding:3px;width:"+localStorageData.pos.width+"px;max-height:300px;border:grey solid 1px;background:linear-gradient(45deg, #ff007f, #ff00ff, #007fff, #00ffff, #00ff7f, #7fff00, #ffff00, #ff7f00, #ff0000);background-size: 400% 400%;z-index:1001;animation:epicRainbowBackground 10s ease-in-out infinite;}#Auto-X-default-wrapper{display:flex;flex-direction:row;flex-wrap:wrap;align-items:center;}#Auto-X-button,#Auto-X-button-back{margin:3px;position:relative;height:17px;width:17px;}.Auto-X-input{font-weight:bold;position:relative;height:12px;width:60px;text-align:center;}#Auto-X-input-lvl,#Auto-X-input-back{margin:0 0 2px 4px;}.Auto-X-ON{background:red;}.Auto-X-OFF{background:#add8e6;}#Auto-X-additional-wrapper{display:flex;flex-direction:column;flex-wrap:wrap;align-items:center;}.Auto-X-button{cursor:pointer;margin:1px;font-weight:bold;}#Auto-X-button-walk{margin:3px 0 1px;}#Auto-X-arrow{content:'';display:block;border-bottom:1px solid grey;border-right:1px solid grey;transform:rotate(45deg);height:8px;width:8px;position:absolute;bottom:-5.1px;left:48px;cursor:pointer;background:black;}@keyframes epicRainbowBackground{0%{background-position:0% 50%;}25%{background-position:50% 100%;}50%{background-position:100% 50%;}75%{background-position:50% 0%;}100%{background-position:0% 50%;}}";
document.head.append(style);

        window.$('#Auto-X').draggable({
            cancel: "#Auto-X-arrow, .Auto-X-input",
            stop: () => {
                localStorageData.pos.x = main.style.left;
                localStorageData.pos.y = main.style.top;
                saveSettings();
            }
        });
    }

    function initJS() {
        if (currentSettings.enabled) setTrackInterval();
        if (currentSettings.enabledEscape) initEscape();
        if (currentSettings.enabledFight) initAutoFight();
    }
function observeInterfaceChange() {
    const observer = new MutationObserver(() => {
        if (document.getElementById('Auto-X') === null) {
            initHTML(); // Ponowne inicjowanie okna, gdy zniknie
        }
    });

    const config = { childList: true, subtree: true };
    observer.observe(document.body, config);
}

observeInterfaceChange();

    initHTML();
    initJS();
})();
