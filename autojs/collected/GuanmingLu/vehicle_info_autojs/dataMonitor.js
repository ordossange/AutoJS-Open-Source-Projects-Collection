const vehicle = Packages.me.guanming.vehicle.infolib.Vehicle;
const sensor = Packages.me.guanming.vehicle.infolib.Sensor;
const control = Packages.me.guanming.vehicle.infolib.Control;

// 封装一个关闭全景的方法：车辆影像打开，且不在泊车中，按下返回退出
function close360() {
    if (
        vehicle.shell("dumpsys activity top | grep ACTIVITY | tail -n 1", 1000).includes("com.byd.avc/.AutoVideoActivity") &&
        sensor.adasApaParkingStatus().raw == 0
    ) back();
}

// 封装门窗控制所需字段
function windowControl(getDoor, getWindow, closeWindow, ventWindow) {
    return {
        getDoor,
        getWindow,
        closeWindow,
        ventWindow,
        lastDoor: 0,
        windowChanged: false
    };
}

// 百公里能耗转字符串（含折算后油耗）
function getConStr(elec, fuel) {
    return elec.format(1, " 度 + ") + fuel.format(1, " 升 = ") + Number(elec.value / 3.6 + fuel.value).toFixed(1) + " 升";
}

module.exports = {
    col1Source: {
        voltage12v: "蓄电池",
        currentTripTime: "本次时间",
        currentTripKm: "本次里程",
        maxBatTemp: "电池温度",
        cellVoltageDelta: "电芯压差",
        engineRpm: "发动机",
        frontMotorRpm: "前电机",
        rearMotorRpm: "后电机",
    },
    row1Source: {
        currentTripCon: "本次能耗"
    },
    row2Source: {
        instantElecCon: "瞬时电耗",
        instantFuelCon: "瞬时油耗"
    },
    row3Source: {
        conPer100km: "百公里能耗"
    },

    setupLoop: function (floatyView, regLoop) {
        floatyView.conPer100km.attr("w", "200");
        floatyView.currentTripCon.attr("w", "200");
        floatyView.instantElecCon.attr("w", "93");
        floatyView.instantFuelCon.attr("w", "92");

        regLoop(() => {
            floatyView.voltage12v.setText(sensor.voltage12v().format(2));

            const currentTripHours = sensor.instrumentJourneyTimeHours();
            const currentTripMinutes = sensor.currentTripDrivingTimeMin();
            floatyView.currentTripTime.setText(
                currentTripHours.value < 1 ?
                    currentTripMinutes.format() :
                    parseInt(currentTripHours.value) + "h " + currentTripMinutes.format(0, "m")
            );

            floatyView.currentTripCon.setText(getConStr(sensor.currentTripElecKwh(), sensor.currentTripFuelL()));

            floatyView.currentTripKm.setText(sensor.instrumentJourneyMileageKm().format(1));

            floatyView.maxBatTemp.setText(sensor.maxBatTemp().format());

            // 压差计算：最大值 - 最小值，结果以毫伏为单位
            floatyView.cellVoltageDelta.setText(((
                sensor.maxCellVoltage().value - sensor.minCellVoltage().value
            ) * 1000).toFixed(0) + " mV");

            floatyView.conPer100km.setText(getConStr(sensor.elecConPer100km(), sensor.fuelConPer100km()));
        }, 10000);

        regLoop(() => {
            // 发动机转速，主/备 两个源，数据异常时自动切换
            let engineRpm = sensor.engineRpm().value;
            if (engineRpm === null || engineRpm < 1 || engineRpm >= 8000) engineRpm = sensor.engineRpm2().value;
            if (engineRpm === null || engineRpm < 0 || engineRpm >= 8000) floatyView.engineRpm.setText("--");
            else floatyView.engineRpm.setText(Number(engineRpm).toFixed(0));

            floatyView.frontMotorRpm.setText(sensor.frontMotorRpm().format(0, ""));

            // 后电机转速，主/备 两个源，数据异常时自动切换
            let rearMotorRpm = sensor.rearMotorRpm().value;
            if (rearMotorRpm === null || rearMotorRpm <= 0) rearMotorRpm = sensor.rearMotorRpm2().value;
            if (rearMotorRpm === null || rearMotorRpm <= 2) floatyView.rearMotorRpm.setText("0");
            else floatyView.rearMotorRpm.setText(Number(rearMotorRpm).toFixed(0));

            floatyView.instantFuelCon.setText(sensor.instantFuelCon().format(1, " " + sensor.instantFuelConUnit().format()));
        }, 250);

        let lastGear = "P";
        regLoop(() => {
            const gear = sensor.gear().format();
            if (lastGear === "P" && gear !== "P") {
                // P -> not P：打开 360
                launch("com.byd.avc");
            } else if (lastGear !== "P" && gear === "P") {
                // not P -> P：解锁、关日行灯、关 360
                control.doorsUnlock();
                control.drlOff();
                close360();
            }
            lastGear = gear;
        }, 500);

        const windowControlList = [
            windowControl(sensor.doorFL, sensor.windowFL, control.windowDriverClose, control.windowDriverVent),
            windowControl(sensor.doorFR, sensor.windowFR, control.windowPassengerClose, control.windowPassengerVent),
            windowControl(sensor.doorRL, sensor.windowRL, control.windowRearLeftClose, control.windowRearLeftVent),
            windowControl(sensor.doorRR, sensor.windowRR, control.windowRearRightClose, control.windowRearRightVent)
        ];
        let lastSpeed = 0;
        let is360closed = false;
        regLoop(() => {
            for (let i of windowControlList) {
                var door = i.getDoor().raw;
                if (i.lastDoor == 0 && door == 1) {
                    // 开门且窗户关着，则留缝
                    if (i.getWindow().value <= 13) {
                        i.ventWindow();
                        i.windowChanged = true;
                    }
                } else if (i.lastDoor == 1 && door == 0 && i.windowChanged) {
                    // 关门且窗户有缝，则关窗
                    if (i.getWindow().value <= 13) i.closeWindow();
                    i.windowChanged = false;
                }
                i.lastDoor = door;
            }

            const speed = sensor.speed().value;
            if (lastSpeed <= 30 && speed > 30) {
                // 高速关闭 360
                close360();
                is360closed = true;
            } else if (lastSpeed > 20 && speed <= 20 && is360closed) {
                // 低速打开 360
                launch("com.byd.avc");
                is360closed = false;
            }
            lastSpeed = speed;

            // 计算瞬时电耗
            const power = sensor.power();
            const kWhPer100km = 100 * power.value / speed;
            floatyView.instantElecCon.setText(
                kWhPer100km <= -100 || kWhPer100km >= 100 ?
                    power.format(1) :
                    (parseInt(Math.abs(kWhPer100km)) + "度/h")
            );
        }, 200);
    }
};
