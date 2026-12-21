package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Set;
import java.util.regex.Pattern;
import okhttp3.Call;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes2.dex */
final class ServiceMethod<R, T> {
    static final String PARAM = "[a-zA-Z][a-zA-Z0-9_-]*";
    static final Pattern PARAM_NAME_REGEX;
    static final Pattern PARAM_URL_REGEX;
    private final HttpUrl baseUrl;
    final CallAdapter<R, T> callAdapter;
    final Call.Factory callFactory;
    private final MediaType contentType;
    private final boolean hasBody;
    private final Headers headers;
    private final String httpMethod;
    private final boolean isFormEncoded;
    private final boolean isMultipart;
    private final ParameterHandler<?>[] parameterHandlers;
    private final String relativeUrl;
    private final Converter<ResponseBody, R> responseConverter;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.String r0 = "\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            retrofit2.ServiceMethod.PARAM_URL_REGEX = r0
            java.lang.String r0 = "[a-zA-Z][a-zA-Z0-9_-]*"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            retrofit2.ServiceMethod.PARAM_NAME_REGEX = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.ServiceMethod.<clinit>():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    ServiceMethod(retrofit2.ServiceMethod.Builder<R, T> r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.<init>()
            retrofit2.Retrofit r0 = r2.retrofit
            okhttp3.Call$Factory r0 = r0.callFactory()
            r1.callFactory = r0
            retrofit2.CallAdapter<T, R> r0 = r2.callAdapter
            r1.callAdapter = r0
            retrofit2.Retrofit r0 = r2.retrofit
            okhttp3.HttpUrl r0 = r0.baseUrl()
            r1.baseUrl = r0
            retrofit2.Converter<okhttp3.ResponseBody, T> r0 = r2.responseConverter
            r1.responseConverter = r0
            java.lang.String r0 = r2.httpMethod
            r1.httpMethod = r0
            java.lang.String r0 = r2.relativeUrl
            r1.relativeUrl = r0
            okhttp3.Headers r0 = r2.headers
            r1.headers = r0
            okhttp3.MediaType r0 = r2.contentType
            r1.contentType = r0
            boolean r0 = r2.hasBody
            r1.hasBody = r0
            boolean r0 = r2.isFormEncoded
            r1.isFormEncoded = r0
            boolean r0 = r2.isMultipart
            r1.isMultipart = r0
            retrofit2.ParameterHandler<?>[] r2 = r2.parameterHandlers
            r1.parameterHandlers = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.ServiceMethod.<init>(retrofit2.ServiceMethod$Builder):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    okhttp3.Request toRequest(java.lang.Object... r11) throws java.io.IOException {
        /*
            r10 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            retrofit2.RequestBuilder r9 = new retrofit2.RequestBuilder
            java.lang.String r1 = r10.httpMethod
            okhttp3.HttpUrl r2 = r10.baseUrl
            java.lang.String r3 = r10.relativeUrl
            okhttp3.Headers r4 = r10.headers
            okhttp3.MediaType r5 = r10.contentType
            boolean r6 = r10.hasBody
            boolean r7 = r10.isFormEncoded
            boolean r8 = r10.isMultipart
            r0 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            retrofit2.ParameterHandler<?>[] r0 = r10.parameterHandlers
            r1 = 0
            if (r11 == 0) goto L22
            int r2 = r11.length
            goto L23
        L22:
            r2 = r1
        L23:
            int r3 = r0.length
            if (r2 != r3) goto L37
        L26:
            if (r1 >= r2) goto L32
            r3 = r0[r1]
            r4 = r11[r1]
            r3.apply(r9, r4)
            int r1 = r1 + 1
            goto L26
        L32:
            okhttp3.Request r11 = r9.build()
            return r11
        L37:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Argument count ("
            r1.<init>(r3)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ") doesn't match expected count ("
            java.lang.StringBuilder r1 = r1.append(r2)
            int r0 = r0.length
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r1 = ")"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r11.<init>(r0)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.ServiceMethod.toRequest(java.lang.Object[]):okhttp3.Request");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    R toResponse(okhttp3.ResponseBody r2) throws java.io.IOException {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            retrofit2.Converter<okhttp3.ResponseBody, R> r0 = r1.responseConverter
            java.lang.Object r2 = r0.convert(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.ServiceMethod.toResponse(okhttp3.ResponseBody):java.lang.Object");
    }

    static final class Builder<T, R> {
        CallAdapter<T, R> callAdapter;
        MediaType contentType;
        boolean gotBody;
        boolean gotField;
        boolean gotPart;
        boolean gotPath;
        boolean gotQuery;
        boolean gotUrl;
        boolean hasBody;
        Headers headers;
        String httpMethod;
        boolean isFormEncoded;
        boolean isMultipart;
        final Method method;
        final Annotation[] methodAnnotations;
        final Annotation[][] parameterAnnotationsArray;
        ParameterHandler<?>[] parameterHandlers;
        final Type[] parameterTypes;
        String relativeUrl;
        Set<String> relativeUrlParamNames;
        Converter<ResponseBody, T> responseConverter;
        Type responseType;
        final Retrofit retrofit;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        Builder(retrofit2.Retrofit r2, java.lang.reflect.Method r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                r1.retrofit = r2
                r1.method = r3
                java.lang.annotation.Annotation[] r2 = r3.getAnnotations()
                r1.methodAnnotations = r2
                java.lang.reflect.Type[] r2 = r3.getGenericParameterTypes()
                r1.parameterTypes = r2
                java.lang.annotation.Annotation[][] r2 = r3.getParameterAnnotations()
                r1.parameterAnnotationsArray = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.ServiceMethod.Builder.<init>(retrofit2.Retrofit, java.lang.reflect.Method):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public retrofit2.ServiceMethod build() {
            /*
                Method dump skipped, instruction units count: 273
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.ServiceMethod.Builder.build():retrofit2.ServiceMethod");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private retrofit2.CallAdapter<T, R> createCallAdapter() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.reflect.Method r0 = r3.method
                java.lang.reflect.Type r0 = r0.getGenericReturnType()
                boolean r1 = retrofit2.Utils.hasUnresolvableType(r0)
                if (r1 != 0) goto L38
                java.lang.Class r1 = java.lang.Void.TYPE
                if (r0 == r1) goto L2e
                java.lang.reflect.Method r1 = r3.method
                java.lang.annotation.Annotation[] r1 = r1.getAnnotations()
                retrofit2.Retrofit r2 = r3.retrofit     // Catch: java.lang.RuntimeException -> L22
                retrofit2.CallAdapter r0 = r2.callAdapter(r0, r1)     // Catch: java.lang.RuntimeException -> L22
                return r0
            L22:
                r1 = move-exception
                java.lang.String r2 = "Unable to create call adapter for %s"
                java.lang.Object[] r0 = new java.lang.Object[]{r0}
                java.lang.RuntimeException r0 = r3.methodError(r1, r2, r0)
                throw r0
            L2e:
                r0 = 0
                java.lang.Object[] r0 = new java.lang.Object[r0]
                java.lang.String r1 = "Service methods cannot return void."
                java.lang.RuntimeException r0 = r3.methodError(r1, r0)
                throw r0
            L38:
                java.lang.String r1 = "Method return type must not include a type variable or wildcard: %s"
                java.lang.Object[] r0 = new java.lang.Object[]{r0}
                java.lang.RuntimeException r0 = r3.methodError(r1, r0)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.ServiceMethod.Builder.createCallAdapter():retrofit2.CallAdapter");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private void parseMethodAnnotation(java.lang.annotation.Annotation r5) {
            /*
                Method dump skipped, instruction units count: 233
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.ServiceMethod.Builder.parseMethodAnnotation(java.lang.annotation.Annotation):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private void parseHttpMethodAndPath(java.lang.String r2, java.lang.String r3, boolean r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r0 = r1.httpMethod
                if (r0 != 0) goto L4c
                r1.httpMethod = r2
                r1.hasBody = r4
                boolean r2 = r3.isEmpty()
                if (r2 == 0) goto L14
                return
            L14:
                r2 = 63
                int r2 = r3.indexOf(r2)
                r4 = -1
                if (r2 == r4) goto L43
                int r4 = r3.length()
                int r4 = r4 + (-1)
                if (r2 >= r4) goto L43
                int r2 = r2 + 1
                java.lang.String r2 = r3.substring(r2)
                java.util.regex.Pattern r4 = retrofit2.ServiceMethod.PARAM_URL_REGEX
                java.util.regex.Matcher r4 = r4.matcher(r2)
                boolean r4 = r4.find()
                if (r4 != 0) goto L38
                goto L43
            L38:
                java.lang.String r3 = "URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query."
                java.lang.Object[] r2 = new java.lang.Object[]{r2}
                java.lang.RuntimeException r2 = r1.methodError(r3, r2)
                throw r2
            L43:
                r1.relativeUrl = r3
                java.util.Set r2 = retrofit2.ServiceMethod.parsePathParameters(r3)
                r1.relativeUrlParamNames = r2
                return
            L4c:
                java.lang.String r3 = "Only one HTTP method is allowed. Found: %s and %s."
                java.lang.Object[] r2 = new java.lang.Object[]{r0, r2}
                java.lang.RuntimeException r2 = r1.methodError(r3, r2)
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.ServiceMethod.Builder.parseHttpMethodAndPath(java.lang.String, java.lang.String, boolean):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private okhttp3.Headers parseHeaders(java.lang.String[] r8) {
            /*
                r7 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                okhttp3.Headers$Builder r0 = new okhttp3.Headers$Builder
                r0.<init>()
                int r1 = r8.length
                r2 = 0
                r3 = r2
            Ld:
                if (r3 >= r1) goto L5f
                r4 = r8[r3]
                r5 = 58
                int r5 = r4.indexOf(r5)
                r6 = -1
                if (r5 == r6) goto L54
                if (r5 == 0) goto L54
                int r6 = r4.length()
                int r6 = r6 + (-1)
                if (r5 == r6) goto L54
                java.lang.String r6 = r4.substring(r2, r5)
                int r5 = r5 + 1
                java.lang.String r4 = r4.substring(r5)
                java.lang.String r4 = r4.trim()
                java.lang.String r5 = "Content-Type"
                boolean r5 = r5.equalsIgnoreCase(r6)
                if (r5 == 0) goto L4e
                okhttp3.MediaType r5 = okhttp3.MediaType.parse(r4)
                if (r5 == 0) goto L43
                r7.contentType = r5
                goto L51
            L43:
                java.lang.String r8 = "Malformed content type: %s"
                java.lang.Object[] r0 = new java.lang.Object[]{r4}
                java.lang.RuntimeException r8 = r7.methodError(r8, r0)
                throw r8
            L4e:
                r0.add(r6, r4)
            L51:
                int r3 = r3 + 1
                goto Ld
            L54:
                java.lang.String r8 = "@Headers value must be in the form \"Name: Value\". Found: \"%s\""
                java.lang.Object[] r0 = new java.lang.Object[]{r4}
                java.lang.RuntimeException r8 = r7.methodError(r8, r0)
                throw r8
            L5f:
                okhttp3.Headers r8 = r0.build()
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.ServiceMethod.Builder.parseHeaders(java.lang.String[]):okhttp3.Headers");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private retrofit2.ParameterHandler<?> parseParameter(int r6, java.lang.reflect.Type r7, java.lang.annotation.Annotation[] r8) {
            /*
                r5 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r8.length
                r1 = 0
                r2 = 0
                r3 = r2
            L9:
                if (r3 >= r0) goto L23
                r4 = r8[r3]
                retrofit2.ParameterHandler r4 = r5.parseParameterAnnotation(r6, r7, r8, r4)
                if (r4 != 0) goto L14
                goto L17
            L14:
                if (r1 != 0) goto L1a
                r1 = r4
            L17:
                int r3 = r3 + 1
                goto L9
            L1a:
                java.lang.String r7 = "Multiple Retrofit annotations found, only one allowed."
                java.lang.Object[] r8 = new java.lang.Object[r2]
                java.lang.RuntimeException r6 = r5.parameterError(r6, r7, r8)
                throw r6
            L23:
                if (r1 == 0) goto L26
                return r1
            L26:
                java.lang.String r7 = "No Retrofit annotation found."
                java.lang.Object[] r8 = new java.lang.Object[r2]
                java.lang.RuntimeException r6 = r5.parameterError(r6, r7, r8)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.ServiceMethod.Builder.parseParameter(int, java.lang.reflect.Type, java.lang.annotation.Annotation[]):retrofit2.ParameterHandler");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private retrofit2.ParameterHandler<?> parseParameterAnnotation(int r10, java.lang.reflect.Type r11, java.lang.annotation.Annotation[] r12, java.lang.annotation.Annotation r13) {
            /*
                Method dump skipped, instruction units count: 1625
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.ServiceMethod.Builder.parseParameterAnnotation(int, java.lang.reflect.Type, java.lang.annotation.Annotation[], java.lang.annotation.Annotation):retrofit2.ParameterHandler");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private void validatePathName(int r2, java.lang.String r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.util.regex.Pattern r0 = retrofit2.ServiceMethod.PARAM_NAME_REGEX
                java.util.regex.Matcher r0 = r0.matcher(r3)
                boolean r0 = r0.matches()
                if (r0 == 0) goto L27
                java.util.Set<java.lang.String> r0 = r1.relativeUrlParamNames
                boolean r0 = r0.contains(r3)
                if (r0 == 0) goto L1a
                return
            L1a:
                java.lang.String r0 = r1.relativeUrl
                java.lang.Object[] r3 = new java.lang.Object[]{r0, r3}
                java.lang.String r0 = "URL \"%s\" does not contain \"{%s}\"."
                java.lang.RuntimeException r2 = r1.parameterError(r2, r0, r3)
                throw r2
            L27:
                java.util.regex.Pattern r0 = retrofit2.ServiceMethod.PARAM_URL_REGEX
                java.lang.String r0 = r0.pattern()
                java.lang.Object[] r3 = new java.lang.Object[]{r0, r3}
                java.lang.String r0 = "@Path parameter name must match %s. Found: %s"
                java.lang.RuntimeException r2 = r1.parameterError(r2, r0, r3)
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.ServiceMethod.Builder.validatePathName(int, java.lang.String):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private retrofit2.Converter<okhttp3.ResponseBody, T> createResponseConverter() {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.reflect.Method r0 = r3.method
                java.lang.annotation.Annotation[] r0 = r0.getAnnotations()
                retrofit2.Retrofit r1 = r3.retrofit     // Catch: java.lang.RuntimeException -> L14
                java.lang.reflect.Type r2 = r3.responseType     // Catch: java.lang.RuntimeException -> L14
                retrofit2.Converter r0 = r1.responseBodyConverter(r2, r0)     // Catch: java.lang.RuntimeException -> L14
                return r0
            L14:
                r0 = move-exception
                java.lang.reflect.Type r1 = r3.responseType
                java.lang.Object[] r1 = new java.lang.Object[]{r1}
                java.lang.String r2 = "Unable to create converter for %s"
                java.lang.RuntimeException r0 = r3.methodError(r0, r2, r1)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.ServiceMethod.Builder.createResponseConverter():retrofit2.Converter");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private java.lang.RuntimeException methodError(java.lang.String r2, java.lang.Object... r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                java.lang.RuntimeException r2 = r1.methodError(r0, r2, r3)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.ServiceMethod.Builder.methodError(java.lang.String, java.lang.Object[]):java.lang.RuntimeException");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private java.lang.RuntimeException methodError(java.lang.Throwable r2, java.lang.String r3, java.lang.Object... r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r3 = java.lang.String.format(r3, r4)
                java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.StringBuilder r3 = r0.append(r3)
                java.lang.String r0 = "\n    for method "
                java.lang.StringBuilder r3 = r3.append(r0)
                java.lang.reflect.Method r0 = r1.method
                java.lang.Class r0 = r0.getDeclaringClass()
                java.lang.String r0 = r0.getSimpleName()
                java.lang.StringBuilder r3 = r3.append(r0)
                java.lang.String r0 = "."
                java.lang.StringBuilder r3 = r3.append(r0)
                java.lang.reflect.Method r0 = r1.method
                java.lang.String r0 = r0.getName()
                java.lang.StringBuilder r3 = r3.append(r0)
                java.lang.String r3 = r3.toString()
                r4.<init>(r3, r2)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.ServiceMethod.Builder.methodError(java.lang.Throwable, java.lang.String, java.lang.Object[]):java.lang.RuntimeException");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private java.lang.RuntimeException parameterError(java.lang.Throwable r2, int r3, java.lang.String r4, java.lang.Object... r5) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.StringBuilder r4 = r0.append(r4)
                java.lang.String r0 = " (parameter #"
                java.lang.StringBuilder r4 = r4.append(r0)
                int r3 = r3 + 1
                java.lang.StringBuilder r3 = r4.append(r3)
                java.lang.String r4 = ")"
                java.lang.StringBuilder r3 = r3.append(r4)
                java.lang.String r3 = r3.toString()
                java.lang.RuntimeException r2 = r1.methodError(r2, r3, r5)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.ServiceMethod.Builder.parameterError(java.lang.Throwable, int, java.lang.String, java.lang.Object[]):java.lang.RuntimeException");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private java.lang.RuntimeException parameterError(int r2, java.lang.String r3, java.lang.Object... r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.StringBuilder r3 = r0.append(r3)
                java.lang.String r0 = " (parameter #"
                java.lang.StringBuilder r3 = r3.append(r0)
                int r2 = r2 + 1
                java.lang.StringBuilder r2 = r3.append(r2)
                java.lang.String r3 = ")"
                java.lang.StringBuilder r2 = r2.append(r3)
                java.lang.String r2 = r2.toString()
                java.lang.RuntimeException r2 = r1.methodError(r2, r4)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: retrofit2.ServiceMethod.Builder.parameterError(int, java.lang.String, java.lang.Object[]):java.lang.RuntimeException");
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static java.util.Set<java.lang.String> parsePathParameters(java.lang.String r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.util.regex.Pattern r0 = retrofit2.ServiceMethod.PARAM_URL_REGEX
            java.util.regex.Matcher r2 = r0.matcher(r2)
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
        L10:
            boolean r1 = r2.find()
            if (r1 == 0) goto L1f
            r1 = 1
            java.lang.String r1 = r2.group(r1)
            r0.add(r1)
            goto L10
        L1f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.ServiceMethod.parsePathParameters(java.lang.String):java.util.Set");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static java.lang.Class<?> boxIfPrimitive(java.lang.Class<?> r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Class r0 = java.lang.Boolean.TYPE
            if (r0 != r1) goto Lc
            java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
            return r1
        Lc:
            java.lang.Class r0 = java.lang.Byte.TYPE
            if (r0 != r1) goto L13
            java.lang.Class<java.lang.Byte> r1 = java.lang.Byte.class
            return r1
        L13:
            java.lang.Class r0 = java.lang.Character.TYPE
            if (r0 != r1) goto L1a
            java.lang.Class<java.lang.Character> r1 = java.lang.Character.class
            return r1
        L1a:
            java.lang.Class r0 = java.lang.Double.TYPE
            if (r0 != r1) goto L21
            java.lang.Class<java.lang.Double> r1 = java.lang.Double.class
            return r1
        L21:
            java.lang.Class r0 = java.lang.Float.TYPE
            if (r0 != r1) goto L28
            java.lang.Class<java.lang.Float> r1 = java.lang.Float.class
            return r1
        L28:
            java.lang.Class r0 = java.lang.Integer.TYPE
            if (r0 != r1) goto L2f
            java.lang.Class<java.lang.Integer> r1 = java.lang.Integer.class
            return r1
        L2f:
            java.lang.Class r0 = java.lang.Long.TYPE
            if (r0 != r1) goto L36
            java.lang.Class<java.lang.Long> r1 = java.lang.Long.class
            return r1
        L36:
            java.lang.Class r0 = java.lang.Short.TYPE
            if (r0 != r1) goto L3c
            java.lang.Class<java.lang.Short> r1 = java.lang.Short.class
        L3c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.ServiceMethod.boxIfPrimitive(java.lang.Class):java.lang.Class");
    }
}
