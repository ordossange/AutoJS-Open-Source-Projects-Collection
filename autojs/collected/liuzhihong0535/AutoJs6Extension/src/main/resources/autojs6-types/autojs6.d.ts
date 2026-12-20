// AutoJs6 Global API Type Definitions for WebStorm
// Version: 6.7.0

declare function id(id: string): UiSelector;
declare function id(id: string, className: string): UiSelector;

declare function desc(text: string): UiSelector;
declare function text(text: string): UiSelector;
declare function className(name: string): UiSelector;

declare function click(x: number, y: number): void;
declare function longClick(x: number, y: number): void;
declare function press(x: number, y: number, duration: number): void;
declare function swipe(x1: number, y1: number, x2: number, y2: number, duration: number): void;
declare function gesture(gesture: number, duration: number): void;
declare function gestures(gestures: Gesture[]): void;
declare function pinch(scale: number): void;

interface Gesture {
    action: 'move' | 'down' | 'up';
    x: number;
    y: number;
    delay?: number;
}

interface UiSelector {
    id(id: string): UiSelector;
    desc(text: string): UiSelector;
    text(text: string): UiSelector;
    className(name: string): UiSelector;
    textContains(text: string): UiSelector;
    textStartsWith(text: string): UiSelector;
    textEndsWith(text: string): UiSelector;
    textMatches(regex: string): UiSelector;
    descContains(text: string): UiSelector;
    descStartsWith(text: string): UiSelector;
    descEndsWith(text: string): UiSelector;
    descMatches(regex: string): UiSelector;
    idContains(id: string): UiSelector;
    idStartsWith(id: string): UiSelector;
    idEndsWith(id: string): UiSelector;
    idMatches(regex: string): UiSelector;
    classNameContains(name: string): UiSelector;
    classNameStartsWith(name: string): UiSelector;
    classNameEndsWith(name: string): UiSelector;
    classNameMatches(regex: string): UiSelector;
    type(type: string): UiSelector;
    packageName(pkg: string): UiSelector;
    packageNameContains(pkg: string): UiSelector;
    clickable(b?: boolean): UiSelector;
    longClickable(b?: boolean): UiSelector;
    checkable(b?: boolean): UiSelector;
    checked(b?: boolean): UiSelector;
    scrollable(b?: boolean): UiSelector;
    selected(b?: boolean): UiSelector;
    editable(b?: boolean): UiSelector;
    enabled(b?: boolean): UiSelector;
    focusable(b?: boolean): UiSelector;
    focused(b?: boolean): UiSelector;
    visibleToUser(b?: boolean): UiSelector;
    depth(d: number): UiSelector;
    row(r: number): UiSelector;
    column(c: number): UiSelector;
    drawingOrder(d: number): UiSelector;
    childCount(count: number): UiSelector;
    bounds(left: number, top: number, right: number, bottom: number): UiSelector;
    boundsInside(left: number, top: number, right: number, bottom: number): UiSelector;
    boundsContains(left: number, top: number, right: number, bottom: number): UiSelector;
    selector(): UiSelector;
    from(parent: UiObject | UiSelector): UiSelector;
    findOne(timeout?: number): UiObject | null;
    findOne(filter: (obj: UiObject) => boolean): UiObject | null;
    find(): UiObject[];
    find(filter: (obj: UiObject) => boolean): UiObject[];
    waitFor(): UiObject;
    exists(): boolean;
    untilFind(): UiObject[];
}

interface UiObject {
    click(): void;
    longClick(): void;
    setText(text: string): void;
    input(text: string): void;
    copy(): void;
    cut(): void;
    paste(): void;
    scrollForward(): void;
    scrollBackward(): void;
    scrollTo(): void;
    select(): void;
    collapse(): void;
    expand(): void;
    children(): UiObject[];
    child(i: number): UiObject;
    parent(): UiObject;
    bounds(): Rect;
    text(): string;
    desc(): string;
    id(): string;
    className(): string;
    selected(): boolean;
    checked(): boolean;
    checkable(): boolean;
    clickable(): boolean;
    enabled(): boolean;
    focusable(): boolean;
    focused(): boolean;
    scrollable(): boolean;
    editable(): boolean;
    visibleToUser(): boolean;
    drawingOrder(): number;
    rowCount(): number;
    collection(containers?: string[], className?: string, containersName?: string): UiObjectCollection;
    collection(className: string): UiObjectCollection;
    one(trigger?: Function): UiObject;
    layout(): string;
}

interface UiObjectCollection {
    get(i: number): UiObject;
    find(text: string, contians?: boolean): UiObject;
    findByDesc(text: string): UiObject;
    findOne(trigger: Function): UiObject;
    forEach(callback: (item: UiObject) => void): void;
    filter(trigger: Function): UiObjectCollection;
    size(): number;
    empty(): boolean;
    nonEmpty(): boolean;
    has(trigger?: Function): boolean;
    layout(tables?: boolean): string;
}

interface Rect {
    left(): number;
    top(): number;
    right(): number;
    bottom(): number;
    width(): number;
    height(): number;
    centerX(): number;
    centerY(): number;
}

declare function sleep(ms: number): void;
declare function currentPackage(): string;
declare function currentActivity(): string;
declare function setClip(text: string): void;
declare function getClip(): string;
declare function toast(msg: string): void;
declare function exit(): void;
declare function random(min?: number, max?: number): number;
declare function random(): number;
declare function requiresApi(api: number): void;
declare function requiresAutojsVersion(version: string): void;
declare function requestPermission(permission: string): boolean;
declare function log(msg: any, ...args: any[]): void;
declare function print(msg: any, ...args: any[]): void;

declare function launchApp(packageName: string): void;
declare function launch(pkg: string): void;

declare const app: {
    openAppSetting(packageName: string): void;
    openUrl(url: string): void;
    launchApp(packageName: string): void;
    launch(pkg: string): void;
    getPackageName(packageName: string): string;
    getVersionCode(packageName: string): number;
    getVersionName(packageName: string): string;
    getAppName(packageName: string): string;
    openFile(path: string): void;
    viewFile(path: string): void;
    uninstall(packageName: string): void;
    startActivity(intent: any): void;
    sendBroadcast(intent: any): void;
    sendEmail(options: any): void;
};

declare const auto: {
    wait(): void;
    waitFor(): void;
    on(event: string, listener: Function): void;
    off(event: string, listener: Function): void;
};

declare const console: {
    log(msg: any, ...args: any[]): void;
    error(msg: any, ...args: any[]): void;
    warn(msg: any, ...args: any[]): void;
    info(msg: any, ...args: any[]): void;
    verbose(msg: any, ...args: any[]): void;
    time(label?: string): void;
    timeEnd(label?: string): void;
    show(): void;
    clear(): void;
    setSize(width: number, height: number): void;
    setPosition(x: number, y: number): void;
    setGlobalLogConfig(config: any): void;
    capture(): void;
    print(msg: any): void;
};

declare const context: any;
declare const $context: any;

declare const device: {
    width: number;
    height: number;
    brand: string;
    model: string;
    product: string;
    buildId: string;
    serial: string;
    sdkInt: number;
    release: string;
    fingerprint: string;
    imei: string;
    androidId: string;
    mac: string;
    getBattery(): number;
    isCharging(): boolean;
    getTotalMem(): number;
    getAvailMem(): number;
    isScreenOn(): boolean;
    wakeup(): void;
    keepScreenOn(timeout: number): void;
    keepScreenDim(timeout: number): void;
    cancelKeepingAwake(): void;
    vibrate(ms: number): void;
    cancelVibration(): void;
};

declare const engines: {
    all(): string[];
    myEngine(): ScriptEngine;
    execScript(name: string, script: string, config?: any): any;
    execScriptFile(path: string, config?: any): any;
    stop(name: string): void;
    stopAll(): void;
    stopAllAndToast(): void;
};

interface ScriptEngine {
    id(): string;
    getSource(): any;
}

declare const files: {
    read(path: string): string;
    readBytes(path: string): number[];
    write(path: string, text: string): boolean;
    writeBytes(path: string, bytes: number[]): boolean;
    append(path: string, text: string): boolean;
    readDir(path: string): string[];
    create(path: string): boolean;
    createWithDirs(path: string): boolean;
    exists(path: string): boolean;
    isFile(path: string): boolean;
    isDir(path: string): boolean;
    isEmptyDir(path: string): boolean;
    ensureDir(path: string): boolean;
    remove(path: string): boolean;
    removeDir(path: string): boolean;
    listDir(path: string): string[];
    copy(src: string, dst: string): boolean;
    move(src: string, dst: string): boolean;
    rename(path: string, newName: string): boolean;
    getPath(path: string): string;
    getName(path: string): string;
    getExtension(path: string): string;
    getSize(path: string): number;
    getCreatedTime(path: string): number;
    getLastModified(path: string): number;
    setLastModified(path: string, timestamp: number): boolean;
};

declare const http: {
    get(url: string, options?: any, callback?: any): HttpResponse;
    post(url: string, data?: any, options?: any): HttpResponse;
    postJson(url: string, data?: any, options?: any): HttpResponse;
    put(url: string, data?: any, options?: any): HttpResponse;
    delete(url: string, options?: any): HttpResponse;
    request(method: string, url: string, options?: any): HttpResponse;
};

interface HttpResponse {
    statusCode: number;
    statusMessage: string;
    headers: Record<string, string>;
    body: {
        string(): string;
        json(): any;
        bytes(): number[];
        contentType: string;
    };
}

declare const images: {
    captureScreen(path?: string): any;
    captureScreen(options?: any): any;
    pixel(x: number, y: number, path?: string): number;
    pixel(x: number, y: number): number;
    findColor(options?: any): any;
    findColorEquals(options?: any): any;
    findColorInRegion(color: string, x: number, y: number, width: number, height: number): any;
    findMultiColors(options?: any): any;
    load(url: string): any;
    read(path: string): any;
    save(img: any, path: string, format?: string, quality?: number): void;
    fromBase64(base64: string): any;
    toBase64(img: any): string;
    fromFile(path: string): any;
    fromUrl(url: string): any;
    clip(img: any, x: number, y: number, w: number, h: number): any;
    resize(img: any, size: number, options?: any): any;
    scale(img: any, sx: number, sy: number, sw: number, sh: number): any;
    grayscale(img: any): any;
    binary(img: any, threshold: number, inverted?: boolean): any;
    blur(img: any, radius: number): any;
    points(img: any, color: string, threshold: number): any;
};

declare const threads: {
    start(action: Function): any;
    start(options?: any, action?: Function): any;
    shutDownAll(): void;
    current(): any;
    main(): any;
    disarm(): void;
};

declare const dialogs: {
    alert(title: string, content: string, callback?: Function): void;
    confirm(title: string, content: string, callback?: Function): void;
    rawInput(title: string, prefill?: string, callback?: Function): void;
    input(title: string, prefill?: string, callback?: Function): void;
    select(title: string, items: string[], callback?: Function): void;
    singleChoice(title: string, items: string[], index?: number, callback?: Function): void;
    multiChoice(title: string, items: string[], indices?: number[], callback?: Function): void;
    build(properties: any): any;
};

declare const floaty: {
    rawWindow(width: number, height: number): any;
    window(width: number, height: number): any;
    closeAll(): void;
};

declare const media: {
    scanFile(path: string): void;
    playMusic(path: string): void;
    musicSeekTo(ms: number): void;
    pauseMusic(): void;
    resumeMusic(): void;
    stopMusic(): void;
    isMusicPlaying(): boolean;
    getMusicDuration(): number;
    getMusicCurrentPosition(): number;
};

declare const sensors: {
    register(name: string, delay?: number): void;
    unregister(name: string): void;
    unregisterAll(): void;
    ignoresUnsupportedSensor(): void;
};

declare const colors: {
    toString(color: number): string;
    red(color: number): number;
    green(color: number): number;
    blue(color: number): number;
    alpha(color: number): number;
    toBitmap(width: number, height: number, colors: string[], options?: any): any;
};

declare const keys: {
    home(): void;
    back(): void;
    recents(): void;
    notifications(): void;
    quickSettings(): void;
    powerDialog(): void;
    back(options?: any): void;
};

declare const ui: {
    layout(xml: string): any;
    inflate(xml: string): any;
    findView(id: string): any;
    run(action: Function): void;
    finish(): void;
    clear(): void;
};

declare const events: {
    on(name: string, listener: Function): void;
    observeKey(): any;
    observeTouch(): any;
    onKeyDown(keyName: string, listener: Function): void;
    onKeyUp(keyName: string, listener: Function): void;
    onTouch(listener: Function): void;
    setKeyInterceptionEnabled(key: string, enabled: boolean): void;
    observeNotification(): any;
};

declare const accessibility: {
    gesture(gesture: number, duration: number): void;
    gestures(gestures: Gesture[]): void;
    click(x: number, y: number): void;
    longClick(x: number, y: number): void;
    press(x: number, y: number, duration: number): void;
    swipe(x1: number, y1: number, x2: number, y2: number, duration: number): void;
    pinch(scale: number, speed?: number): void;
};

declare const strings: {
    format(format: string, ...args: any[]): string;
    base64(str: string): string;
    md5(str: string): string;
    sha1(str: string): string;
    sha256(str: string): string;
    hmac(message: string, key: string): string;
    random(length?: number, charset?: string): string;
    uuid(options?: any): string;
    compare(s1: string, s2: string, options?: any): number;
    levenshtein(s1: string, s2: string): number;
    charCodeAt(str: string, index: number): number;
};

declare const $shell: any;
declare const runtime: {
    requestPermissions(permissions: string[]): void;
    loadJar(path: string): any;
    loadDex(path: string): any;
};

// Android Java API type declarations (available in AutoJs6 Rhino/V8 runtime)

interface AndroidCursor {
    moveToFirst(): boolean;
    moveToNext(): boolean;
    moveToPosition(position: number): boolean;
    getCount(): number;
    getPosition(): number;
    getColumnIndex(name: string): number;
    getColumnIndexOrThrow(name: string): number;
    getColumnName(columnIndex: number): string;
    getString(columnIndex: number): string;
    getInt(columnIndex: number): number;
    getLong(columnIndex: number): number;
    getFloat(columnIndex: number): number;
    getShort(columnIndex: number): number;
    getDouble(columnIndex: number): number;
    getBlob(columnIndex: number): number[];
    isNull(columnIndex: number): boolean;
    close(): void;
}

interface AndroidUri {
    toString(): string;
    getScheme(): string;
    getAuthority(): string;
    getPath(): string;
    getLastPathSegment(): string;
    getQuery(): string;
}

interface AndroidIntent {
    setData(uri: AndroidUri): AndroidIntent;
    setPackage(packageName: string): AndroidIntent;
    putExtra(key: string, value: any): AndroidIntent;
    addFlags(flags: number): AndroidIntent;
    addCategory(category: string): AndroidIntent;
    setType(type: string): AndroidIntent;
    getAction(): string;
    getData(): AndroidUri;
    getStringExtra(key: string): string;
    getIntExtra(key: string, defaultValue: number): number;
    getExtras(): any;
    getComponent(): any;
    setClassName(packageName: string, className: string): AndroidIntent;
}

interface AndroidContentResolver {
    query(uri: AndroidUri, projection: string[], selection: string | null, selectionArgs: string[] | null, sortOrder: string | null): AndroidCursor;
    insert(uri: AndroidUri, values: any): AndroidUri;
    update(uri: AndroidUri, values: any, where: string | null, whereArgs: string[] | null): number;
    delete(uri: AndroidUri, where: string | null, whereArgs: string[] | null): number;
    openInputStream(uri: AndroidUri): java.io.InputStream;
    openOutputStream(uri: AndroidUri): java.io.OutputStream;
}

interface AndroidMotionEvent {
    getAction(): number;
    getX(): number;
    getY(): number;
    getRawX(): number;
    getRawY(): number;
    getDownTime(): number;
    getEventTime(): number;
    getPointerCount(): number;
}

declare const android: {
    content: {
        Intent: {
            new(action: string): AndroidIntent;
            new(action: string, uri: AndroidUri): AndroidIntent;
            ACTION_MEDIA_SCANNER_SCAN_FILE: string;
            ACTION_VIEW: string;
            ACTION_SEND: string;
            ACTION_MAIN: string;
            ACTION_CALL: string;
            ACTION_DIAL: string;
            EXTRA_TEXT: string;
            EXTRA_STREAM: string;
            EXTRA_SUBJECT: string;
            EXTRA_EMAIL: string;
        };
        ComponentName: { new(pkg: string, cls: string): any };
        ContentValues: { new(): { put(key: string, value: any): void } };
        ContextWrapper: {
            getContentResolver(): AndroidContentResolver;
            sendBroadcast(intent: AndroidIntent): void;
            startActivity(intent: AndroidIntent): void;
            getPackageName(): string;
            getFilesDir(): java.io.File;
            getCacheDir(): java.io.File;
            getExternalFilesDir(type: string): java.io.File;
            getResources(): any;
            getSharedPreferences(name: string, mode: number): any;
        };
        ContentResolver: AndroidContentResolver;
    };
    database: {
        Cursor: AndroidCursor;
    };
    net: {
        Uri: {
            new(uri: string): AndroidUri;
            fromFile(file: java.io.File): AndroidUri;
            parse(uriString: string): AndroidUri;
        };
    };
    os: {
        Environment: {
            getExternalStorageDirectory(): java.io.File;
            getExternalStoragePublicDirectory(type: string): java.io.File;
            getExternalStorageState(): string;
            getRootDirectory(): java.io.File;
            getDataDirectory(): java.io.File;
            isExternalStorageRemovable(): boolean;
            isExternalStorageEmulated(): boolean;
            DIRECTORY_DCIM: string;
            DIRECTORY_DOWNLOADS: string;
            DIRECTORY_PICTURES: string;
            DIRECTORY_MUSIC: string;
            DIRECTORY_MOVIES: string;
            DIRECTORY_DOCUMENTS: string;
        };
        Build: {
            BRAND: string;
            MODEL: string;
            DEVICE: string;
            PRODUCT: string;
            HARDWARE: string;
            BOARD: string;
            FINGERPRINT: string;
            DISPLAY: string;
            SDK_INT: number;
            RELEASE: string;
            MANUFACTURER: string;
            ID: string;
        };
        Bundle: {
            new(): any;
        };
    };
    graphics: {
        Bitmap: {
            createBitmap(width: number, height: number, config: any): any;
            createBitmap(source: any): any;
        };
        Color: {
            RED: number;
            GREEN: number;
            BLUE: number;
            BLACK: number;
            WHITE: number;
            TRANSPARENT: number;
            GRAY: number;
            argb(alpha: number, red: number, green: number, blue: number): number;
            rgb(red: number, green: number, blue: number): number;
            alpha(color: number): number;
            red(color: number): number;
            green(color: number): number;
            blue(color: number): number;
        };
        Matrix: {
            new(): any;
        };
    };
    provider: {
        MediaStore: {
            Images: {
                Media: {
                    EXTERNAL_CONTENT_URI: AndroidUri;
                    INTERNAL_CONTENT_URI: AndroidUri;
                };
                Thumbnails: {
                    EXTERNAL_CONTENT_URI: AndroidUri;
                    MINI_KIND: number;
                    MICRO_KIND: number;
                };
            };
            Video: {
                Media: {
                    EXTERNAL_CONTENT_URI: AndroidUri;
                    INTERNAL_CONTENT_URI: AndroidUri;
                };
                Thumbnails: {
                    EXTERNAL_CONTENT_URI: AndroidUri;
                };
            };
            Audio: {
                Media: {
                    EXTERNAL_CONTENT_URI: AndroidUri;
                    INTERNAL_CONTENT_URI: AndroidUri;
                };
            };
            MediaColumns: {
                DATA: string;
                DISPLAY_NAME: string;
                SIZE: string;
                MIME_TYPE: string;
                DATE_ADDED: string;
                DATE_MODIFIED: string;
                TITLE: string;
                _ID: string;
                WIDTH: string;
                HEIGHT: string;
                DURATION: string;
                BUCKET_DISPLAY_NAME: string;
                BUCKET_ID: string;
            };
            Files: {
                getContentUri(volumeName: string): AndroidUri;
            };
        };
        Settings: {
            System: {
                getInt(resolver: AndroidContentResolver, name: string): number;
                getInt(resolver: AndroidContentResolver, name: string, def: number): number;
                getString(resolver: AndroidContentResolver, name: string): string;
                putInt(resolver: AndroidContentResolver, name: string, value: number): boolean;
                putString(resolver: AndroidContentResolver, name: string, value: string): boolean;
            };
            Secure: {
                getString(resolver: AndroidContentResolver, name: string): string;
                putString(resolver: AndroidContentResolver, name: string, value: string): boolean;
            };
            Global: {
                getString(resolver: AndroidContentResolver, name: string): string;
                putInt(resolver: AndroidContentResolver, name: string, value: number): boolean;
            };
        };
    };
    telephony: {
        TelephonyManager: any;
    };
    widget: {
        Toast: {
            LENGTH_SHORT: number;
            LENGTH_LONG: number;
            makeText(context: any, text: string, duration: number): { show(): void };
        };
    };
    view: {
        View: {
            VISIBLE: number;
            INVISIBLE: number;
            GONE: number;
        };
        ViewGroup: {
            LayoutParams: { new(width: number, height: number): any };
        };
        MotionEvent: {
            ACTION_DOWN: number;
            ACTION_UP: number;
            ACTION_MOVE: number;
            ACTION_CANCEL: number;
            ACTION_POINTER_DOWN: number;
            ACTION_POINTER_UP: number;
        };
    };
    util: {
        Log: {
            v(tag: string, msg: string): number;
            d(tag: string, msg: string): number;
            i(tag: string, msg: string): number;
            w(tag: string, msg: string): number;
            e(tag: string, msg: string): number;
        };
        SparseArray: { new(): any };
    };
};

declare namespace java {
    namespace io {
        class File {
            constructor(path: string);
            constructor(parent: string, child: string);
            constructor(parent: java.io.File, child: string);
            getName(): string;
            getPath(): string;
            getAbsolutePath(): string;
            getParent(): string;
            getParentFile(): java.io.File;
            exists(): boolean;
            isFile(): boolean;
            isDirectory(): boolean;
            canRead(): boolean;
            canWrite(): boolean;
            isHidden(): boolean;
            length(): number;
            lastModified(): number;
            mkdir(): boolean;
            mkdirs(): boolean;
            createNewFile(): boolean;
            delete(): boolean;
            renameTo(dest: java.io.File): boolean;
            listFiles(): java.io.File[];
            list(): string[];
            toURI(): any;
            toURL(): any;
        }
        class FileInputStream {
            constructor(file: java.io.File);
            constructor(path: string);
            read(): number;
            read(bytes: number[]): number;
            available(): number;
            close(): void;
            skip(n: number): number;
        }
        class FileOutputStream {
            constructor(file: java.io.File);
            constructor(path: string);
            constructor(file: java.io.File, append: boolean);
            write(b: number): void;
            write(bytes: number[]): void;
            write(bytes: number[], off: number, len: number): void;
            flush(): void;
            close(): void;
        }
        class BufferedInputStream {
            constructor(inStream: java.io.InputStream);
            read(): number;
            read(bytes: number[]): number;
            available(): number;
            close(): void;
        }
        class BufferedOutputStream {
            constructor(outStream: java.io.OutputStream);
            write(b: number): void;
            write(bytes: number[]): void;
            flush(): void;
            close(): void;
        }
        interface InputStream {
            read(): number;
            read(bytes: number[]): number;
            available(): number;
            close(): void;
            skip(n: number): number;
        }
        interface OutputStream {
            write(b: number): void;
            write(bytes: number[]): void;
            flush(): void;
            close(): void;
        }
        class FileReader {
            constructor(file: java.io.File);
            constructor(path: string);
            read(): number;
            read(cbuf: number[]): number;
            close(): void;
        }
        class FileWriter {
            constructor(file: java.io.File);
            constructor(path: string);
            constructor(file: java.io.File, append: boolean);
            write(cbuf: number[]): void;
            write(str: string): void;
            flush(): void;
            close(): void;
        }
        class BufferedReader {
            constructor(reader: java.io.Reader);
            readLine(): string;
            read(): number;
            read(cbuf: number[], off: number, len: number): number;
            close(): void;
        }
        class BufferedWriter {
            constructor(writer: java.io.Writer);
            write(str: string): void;
            newLine(): void;
            flush(): void;
            close(): void;
        }
        interface Reader {
            read(): number;
            read(cbuf: number[]): number;
            close(): void;
        }
        interface Writer {
            write(str: string): void;
            flush(): void;
            close(): void;
        }
        class ByteArrayOutputStream {
            constructor();
            write(b: number): void;
            write(bytes: number[]): void;
            toByteArray(): number[];
            toString(): string;
            reset(): void;
            size(): number;
        }
        class ByteArrayInputStream {
            constructor(buf: number[]);
            read(): number;
            read(bytes: number[]): number;
            available(): number;
            close(): void;
        }
    }
    namespace net {
        class URL {
            constructor(url: string);
            openConnection(): java.net.HttpURLConnection;
            openStream(): java.io.InputStream;
            getProtocol(): string;
            getHost(): string;
            getPath(): string;
            toString(): string;
        }
        class HttpURLConnection {
            setRequestMethod(method: string): void;
            setRequestProperty(key: string, value: string): void;
            setDoInput(doInput: boolean): void;
            setDoOutput(doOutput: boolean): void;
            setConnectTimeout(timeout: number): void;
            setReadTimeout(timeout: number): void;
            getRequestMethod(): string;
            getResponseCode(): number;
            getResponseMessage(): string;
            getInputStream(): java.io.InputStream;
            getErrorStream(): java.io.InputStream;
            getHeaderField(name: string): string;
            disconnect(): void;
            instanceFollowRedirects: boolean;
        }
        class URI {
            constructor(uri: string);
            toString(): string;
            getScheme(): string;
            getHost(): string;
            getPath(): string;
            getQuery(): string;
            getFragment(): string;
            static create(uri: string): java.net.URI;
        }
    }
    namespace util {
        class UUID {
            static randomUUID(): java.util.UUID;
            toString(): string;
        }
        interface Map<K, V> {
            size(): number;
            isEmpty(): boolean;
            get(key: K): V;
            put(key: K, value: V): V;
            remove(key: K): V;
            containsKey(key: K): boolean;
            containsValue(value: V): boolean;
            keySet(): any;
            values(): any;
            entrySet(): any;
            clear(): void;
            putAll(map: java.util.Map<K, V>): void;
        }
        interface List<T> {
            size(): number;
            isEmpty(): boolean;
            get(index: number): T;
            add(element: T): boolean;
            add(index: number, element: T): void;
            remove(index: number): T;
            remove(element: any): boolean;
            contains(element: any): boolean;
            indexOf(element: any): number;
            clear(): void;
            addAll(collection: any): boolean;
        }
        interface ArrayList<T> extends java.util.List<T> {
            constructor();
            constructor(initialCapacity: number);
        }
        interface HashMap<K, V> extends java.util.Map<K, V> {
            constructor();
        }
        interface HashSet<E> extends java.util.Set<E> {
            constructor();
        }
        interface Set<E> {
            size(): number;
            isEmpty(): boolean;
            contains(element: any): boolean;
            add(element: E): boolean;
            remove(element: any): boolean;
            clear(): void;
        }
        interface Iterator<E> {
            hasNext(): boolean;
            next(): E;
            remove(): void;
        }
    }
    namespace lang {
        class System {
            static currentTimeMillis(): number;
            static nanoTime(): number;
            static arraycopy(src: any, srcPos: number, dest: any, destPos: number, length: number): void;
            static out: {
                println(x: any): void;
                print(x: any): void;
                flush(): void;
            };
            static err: {
                println(x: any): void;
                print(x: any): void;
            };
            static gc(): void;
            static getenv(name: string): string;
            static getProperty(name: string): string;
            static exit(status: number): void;
        }
        class Math {
            static abs(a: number): number;
            static max(a: number, b: number): number;
            static min(a: number, b: number): number;
            static random(): number;
            static round(a: number): number;
            static floor(a: number): number;
            static ceil(a: number): number;
            static pow(a: number, b: number): number;
            static sqrt(a: number): number;
            static sin(a: number): number;
            static cos(a: number): number;
            static tan(a: number): number;
            static log(a: number): number;
            static PI: number;
            static E: number;
        }
        class String {
            constructor(value: string);
            charAt(index: number): string;
            length(): number;
            substring(start: number): string;
            substring(start: number, end: number): string;
            indexOf(str: string): number;
            lastIndexOf(str: string): number;
            startsWith(prefix: string): boolean;
            endsWith(suffix: string): boolean;
            contains(str: string): boolean;
            replace(old: string, new: string): string;
            split(regex: string): string[];
            trim(): string;
            toLowerCase(): string;
            toUpperCase(): string;
            equals(other: any): boolean;
            isEmpty(): boolean;
            valueOf(value: any): string;
            getBytes(): number[];
            toCharArray(): string[];
            matches(regex: string): boolean;
        }
        class Integer {
            static parseInt(s: string): number;
            static parseInt(s: string, radix: number): number;
            static valueOf(s: string): java.lang.Integer;
            static MAX_VALUE: number;
            static MIN_VALUE: number;
            intValue(): number;
            toString(): string;
        }
        class Long {
            static parseLong(s: string): number;
            static valueOf(s: string): java.lang.Long;
            static MAX_VALUE: number;
            static MIN_VALUE: number;
            longValue(): number;
            toString(): string;
        }
        class Double {
            static parseDouble(s: string): number;
            static valueOf(s: string): java.lang.Double;
            static isNaN(value: number): boolean;
            doubleValue(): number;
            toString(): string;
        }
        class Float {
            static parseFloat(s: string): number;
            static valueOf(s: string): java.lang.Float;
            floatValue(): number;
            toString(): string;
        }
        class Boolean {
            static parseBoolean(s: string): boolean;
            static valueOf(s: string): java.lang.Boolean;
            static TRUE: java.lang.Boolean;
            static FALSE: java.lang.Boolean;
            booleanValue(): boolean;
            toString(): string;
        }
        class Exception {
            constructor(message?: string);
            getMessage(): string;
            printStackTrace(): void;
            toString(): string;
        }
        class RuntimeException {
            constructor(message?: string);
            getMessage(): string;
            printStackTrace(): void;
        }
        class Thread {
            constructor(runnable: Runnable);
            static sleep(millis: number): void;
            static sleep(millis: number, nanos: number): void;
            static currentThread(): java.lang.Thread;
            start(): void;
            interrupt(): void;
            isAlive(): boolean;
            getName(): string;
            getPriority(): number;
            setPriority(priority: number): void;
            join(): void;
            join(millis: number): void;
        }
        class Runnable {
            run(): void;
        }
        class StringBuilder {
            constructor();
            constructor(str: string);
            append(str: string): java.lang.StringBuilder;
            append(obj: any): java.lang.StringBuilder;
            insert(offset: number, str: string): java.lang.StringBuilder;
            delete(start: number, end: number): java.lang.StringBuilder;
            replace(start: number, end: number, str: string): java.lang.StringBuilder;
            toString(): string;
            length(): number;
            charAt(index: number): string;
            indexOf(str: string): number;
            reverse(): java.lang.StringBuilder;
        }
        class StringBuffer {
            constructor();
            constructor(str: string);
            append(str: string): java.lang.StringBuffer;
            toString(): string;
            length(): number;
            reverse(): java.lang.StringBuffer;
        }
    }
    namespace text {
        class SimpleDateFormat {
            constructor(pattern: string);
            format(date: any): string;
            parse(source: string): any;
        }
        class DateFormat {
            static getDateInstance(): java.text.DateFormat;
            static getTimeInstance(): java.text.DateFormat;
            static getDateTimeInstance(): java.text.DateFormat;
            format(date: any): string;
        }
        class Date {
            constructor();
            constructor(time: number);
            getTime(): number;
            toString(): string;
            toLocaleString(): string;
        }
    }
}

interface Runnable {
    run(): void;
}
