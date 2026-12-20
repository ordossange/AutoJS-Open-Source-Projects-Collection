(function () {
    console.log("✅ BDRIS Auto-fill শুরু হয়েছে...");

    // লিঙ্গ নির্বাচন Popup
    const genderList = [
        { value: "MALE", label: "পুরুষ", firstNameBn: "মোঃ", firstNameEn: "MD" },
        { value: "FEMALE", label: "মহিলা", firstNameBn: "মোছাঃ", firstNameEn: "MST" },
        { value: "THIRD_GENDER", label: "তৃতীয় লিঙ্গ", firstNameBn: "মোছাঃ", firstNameEn: "MST" },
    ];

    let genderPrompt = "=== লিঙ্গ নির্বাচন করুন ===\n";
    genderList.forEach((g, i) => {
        genderPrompt += `${i + 1}. ${g.label}\n`;
    });

    const genderInput = parseInt(prompt(genderPrompt + "\nযেকোনো নম্বর লিখুন (1-3):"));

    if (isNaN(genderInput) || genderInput < 1 || genderInput > genderList.length) {
        alert("❌ ভুল নম্বর! 1 থেকে 3 এর মধ্যে দিন।");
        return;
    }

    const selectedGender = genderList[genderInput - 1];
    console.log("✅ নির্বাচিত লিঙ্গ:", selectedGender.label);

    // thChild - ভাইবোনের জন্মক্রমিক সংখ্যা নির্বাচন Popup
    let thChildPrompt = "=== ভাইবোনের মধ্যে জন্মক্রমিক সংখ্যা নির্বাচন করুন ===\n";
    for (let i = 1; i <= 20; i++) {
        thChildPrompt += `${i}. ${i}\n`;
    }

    const thChildInput = parseInt(prompt(thChildPrompt + "\nযেকোনো নম্বর লিখুন (1-20):"));

    if (isNaN(thChildInput) || thChildInput < 1 || thChildInput > 20) {
        alert("❌ ভুল নম্বর! 1 থেকে ২০ এর মধ্যে দিন।");
        return;
    }

    console.log("✅ নির্বাচিত thChild:", thChildInput);

    // এখানে gender select ফিল্ডে মান বসানো হচ্ছে
    const genderSelect = document.getElementById('gender');
    if (genderSelect) {
        genderSelect.value = selectedGender.value;
        genderSelect.dispatchEvent(new Event('change', { bubbles: true }));
        console.log(`✅ gender select = "${selectedGender.value}"`);
    }

    // thChild সিলেক্ট ফিল্ডে মান বসানো
    const thChildSelect = document.getElementById('thChild');
    if (thChildSelect) {
        thChildSelect.value = thChildInput.toString();
        thChildSelect.dispatchEvent(new Event('change', { bubbles: true }));
        console.log(`✅ thChild select = "${thChildInput}"`);
    }

    // গ্রাম তালিকা
    const villages = [
        { name: "বাগবাড়ী", en: "Bagbari", wardValue: "30471", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
        { name: "রাখালগাছি", en: "Rakhalgachi", wardValue: "30471", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
        { name: "চকসৈয়দপুর", en: "Choksoiyodpur", wardValue: "30471", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
        { name: "কুশারঘোপ", en: "Kusharghop", wardValue: "30471", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
        { name: "দিঘীরপাড়া", en: "Dighirpara", wardValue: "30472", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
        { name: "দাউদপুর", en: "Daudpur", wardValue: "30472", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
        { name: "পুরকায়েত", en: "Purkayet", wardValue: "30472", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
        { name: "আগাবরগাছা", en: "Agaborgacha", wardValue: "30472", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
        { name: "কর্ণিপাড়া", en: "Kornipara", wardValue: "30472", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
        { name: "ছোটবালুয়া", en: "Choto Baluya", wardValue: "30473", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
        { name: "গবারপাড়া", en: "Gobarpara", wardValue: "30473", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
        { name: "উত্তর আটকড়িয়া", en: "Uttar Atkoria", wardValue: "30474", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
        { name: "ঝিনারপাড়া", en: "Jhinarpara", wardValue: "30474", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
        { name: "দক্ষিণ আটকড়িয়া", en: "Dokkhin Atkoria", wardValue: "30475", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
        { name: "বামুনিয়া", en: "Bamunia", wardValue: "30475", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
        { name: "হাড়িয়াকান্দি", en: "Hariyakandi", wardValue: "30476", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
        { name: "উত্তর দিঘলকান্দি", en: "Uttar Digholkandi", wardValue: "30476", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
        { name: "বালুয়াপাড়া", en: "Baluapara", wardValue: "30476", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
        { name: "রশিদপুর", en: "Rashidpur", wardValue: "30477", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
        { name: "পাতিলাকুড়া", en: "Patilakuda", wardValue: "30477", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
        { name: "রশিনাবাড়ি", en: "Roshinabari", wardValue: "30477", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
        { name: "ধর্মকূল", en: "Dhormokul", wardValue: "30478", postOffice: "কর্পূর-৫৮২১", postOfficeEn: "Karpur-5821" },
        { name: "মহিষাবাড়ী", en: "Mohishabari", wardValue: "30478", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
        { name: "পুগলিয়া", en: "Pugliya", wardValue: "30478", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
        { name: "নগরপাড়া", en: "Nogorpara", wardValue: "30479", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
        { name: "বড় বালুয়া", en: "Boro Baluya", wardValue: "30479", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" },
        { name: "সমজাতাইড়", en: "Somojatair", wardValue: "30479", postOffice: "বালুয়াহাট-৫৮২৬", postOfficeEn: "Baluahat-5826" }
    ];

    // গ্রাম নির্বাচন Popup
    let villagePrompt = "=== গ্রাম নির্বাচন করুন ===\n";
    villages.forEach((v, i) => {
        villagePrompt += `${i + 1}. ${v.name} (ওয়ার্ড: ${v.wardValue.slice(-2)})\n`;
    });

    const villageInput = parseInt(prompt(villagePrompt + "\nযেকোনো নম্বর লিখুন (1-" + villages.length + "):"));

    if (isNaN(villageInput) || villageInput < 1 || villageInput > villages.length) {
        alert("❌ ভুল নম্বর! 1 থেকে " + villages.length + " এর মধ্যে দিন।");
        return;
    }

    const selectedVillage = villages[villageInput - 1];
    console.log("✅ নির্বাচিত গ্রাম:", selectedVillage.name);

    // ফিল্ডে মান বসানোর সহজ ফাংশন
    const fillField = (id, value) => {
        const el = document.getElementById(id);
        if (el) {
            el.value = value;
            el.dispatchEvent(new Event('change', { bubbles: true }));
            console.log(`✅ ${id} = "${value}"`);
        }
    };

    // লিঙ্গ অনুযায়ী নাম পূরণ
    fillField('personFirstNameBn', selectedGender.firstNameBn);
    fillField('personFirstNameEn', selectedGender.firstNameEn);

    fillField('fatherNationality', "1");
    fillField('motherNationality', "1");
    fillField('birthPlaceCountry', "1");

    // বাকি Dropdown লোডের জন্য অপেক্ষা করা ও তারপর মান বসানো
    const waitUntilReady = (id, callback) => {
        const interval = setInterval(() => {
            const el = document.getElementById(id);
            if (el && el.options.length > 1) {
                clearInterval(interval);
                callback(el);
            }
        }, 500);
    };

    waitUntilReady('birthPlaceDiv', (divEl) => {
        divEl.value = "6"; // বিভাগ: রাজশাহী (উদাহরণ)
        divEl.dispatchEvent(new Event('change', { bubbles: true }));

        waitUntilReady('birthPlaceDist', (distEl) => {
            distEl.value = "52"; // জেলা: বগুড়া (উদাহরণ)
            distEl.dispatchEvent(new Event('change', { bubbles: true }));

            waitUntilReady('birthPlaceCityCorpCantOrUpazila', (upaEl) => {
                upaEl.value = "121"; // উপজেলা: সোনাতলা (উদাহরণ)
                upaEl.dispatchEvent(new Event('change', { bubbles: true }));

                waitUntilReady('birthPlacePaurasavaOrUnion', (unionEl) => {
                    unionEl.value = "1356"; // ইউনিয়ন / পৌরসভা (উদাহরণ)
                    unionEl.dispatchEvent(new Event('change', { bubbles: true }));

                    waitUntilReady('birthPlaceWardInPaurasavaOrUnion', (wardEl) => {
                        wardEl.value = selectedVillage.wardValue;
                        wardEl.dispatchEvent(new Event('change', { bubbles: true }));
                        console.log(`✅ birthPlaceWardInPaurasavaOrUnion = "${selectedVillage.wardValue}"`);

                        fillField('birthPlacePostOfc', selectedVillage.postOffice);
                        fillField('birthPlacePostOfcEn', selectedVillage.postOfficeEn);
                        fillField('birthPlaceVilAreaTownBn', "ডাকঘরঃ");
                        fillField('birthPlaceVilAreaTownEn', "Post Office:");
                        fillField('birthPlaceHouseRoadBn', `গ্রাম/রাস্তাঃ ${selectedVillage.name},`);
                        fillField('birthPlaceHouseRoadEn', `Village/Road: ${selectedVillage.en},`);
                        document.getElementById('declaration').checked = true;

                    });
                });
            });
        });
    });
})();