package com.google.common.net;

/* JADX INFO: loaded from: classes2.dex */
@com.google.errorprone.annotations.Immutable
@com.google.common.net.ElementTypesAreNonnullByDefault
public final class MediaType {
    private static final java.lang.String AUDIO_TYPE = "audio";
    private static final java.lang.String WILDCARD = "*";

    @com.google.errorprone.annotations.concurrent.LazyInit
    private int hashCode;
    private final com.google.common.collect.ImmutableListMultimap<java.lang.String, java.lang.String> parameters;

    @javax.annotation.CheckForNull
    @com.google.errorprone.annotations.concurrent.LazyInit
    private com.google.common.base.Optional<java.nio.charset.Charset> parsedCharset;
    private final java.lang.String subtype;

    @javax.annotation.CheckForNull
    @com.google.errorprone.annotations.concurrent.LazyInit
    private java.lang.String toString;
    private final java.lang.String type;
    private static final java.lang.String CHARSET_ATTRIBUTE = "charset";
    private static final com.google.common.collect.ImmutableListMultimap<java.lang.String, java.lang.String> UTF_8_CONSTANT_PARAMETERS = com.google.common.collect.ImmutableListMultimap.of(CHARSET_ATTRIBUTE, com.google.common.base.Ascii.toLowerCase(com.google.common.base.Charsets.UTF_8.name()));
    private static final com.google.common.base.CharMatcher TOKEN_MATCHER = com.google.common.base.CharMatcher.ascii().and(com.google.common.base.CharMatcher.javaIsoControl().negate()).and(com.google.common.base.CharMatcher.isNot(' ')).and(com.google.common.base.CharMatcher.noneOf("()<>@,;:\\\"/[]?="));
    private static final com.google.common.base.CharMatcher QUOTED_TEXT_MATCHER = com.google.common.base.CharMatcher.ascii().and(com.google.common.base.CharMatcher.noneOf("\"\\\r"));
    private static final com.google.common.base.CharMatcher LINEAR_WHITE_SPACE = com.google.common.base.CharMatcher.anyOf(" \t\r\n");
    private static final java.util.Map<com.google.common.net.MediaType, com.google.common.net.MediaType> KNOWN_TYPES = com.google.common.collect.Maps.newHashMap();
    public static final com.google.common.net.MediaType ANY_TYPE = createConstant("*", "*");
    private static final java.lang.String TEXT_TYPE = "text";
    public static final com.google.common.net.MediaType ANY_TEXT_TYPE = createConstant(TEXT_TYPE, "*");
    private static final java.lang.String IMAGE_TYPE = "image";
    public static final com.google.common.net.MediaType ANY_IMAGE_TYPE = createConstant(IMAGE_TYPE, "*");
    public static final com.google.common.net.MediaType ANY_AUDIO_TYPE = createConstant("audio", "*");
    private static final java.lang.String VIDEO_TYPE = "video";
    public static final com.google.common.net.MediaType ANY_VIDEO_TYPE = createConstant(VIDEO_TYPE, "*");
    private static final java.lang.String APPLICATION_TYPE = "application";
    public static final com.google.common.net.MediaType ANY_APPLICATION_TYPE = createConstant(APPLICATION_TYPE, "*");
    private static final java.lang.String FONT_TYPE = "font";
    public static final com.google.common.net.MediaType ANY_FONT_TYPE = createConstant(FONT_TYPE, "*");
    public static final com.google.common.net.MediaType CACHE_MANIFEST_UTF_8 = createConstantUtf8(TEXT_TYPE, "cache-manifest");
    public static final com.google.common.net.MediaType CSS_UTF_8 = createConstantUtf8(TEXT_TYPE, "css");
    public static final com.google.common.net.MediaType CSV_UTF_8 = createConstantUtf8(TEXT_TYPE, "csv");
    public static final com.google.common.net.MediaType HTML_UTF_8 = createConstantUtf8(TEXT_TYPE, "html");
    public static final com.google.common.net.MediaType I_CALENDAR_UTF_8 = createConstantUtf8(TEXT_TYPE, "calendar");
    public static final com.google.common.net.MediaType PLAIN_TEXT_UTF_8 = createConstantUtf8(TEXT_TYPE, "plain");
    public static final com.google.common.net.MediaType TEXT_JAVASCRIPT_UTF_8 = createConstantUtf8(TEXT_TYPE, "javascript");
    public static final com.google.common.net.MediaType TSV_UTF_8 = createConstantUtf8(TEXT_TYPE, "tab-separated-values");
    public static final com.google.common.net.MediaType VCARD_UTF_8 = createConstantUtf8(TEXT_TYPE, "vcard");
    public static final com.google.common.net.MediaType WML_UTF_8 = createConstantUtf8(TEXT_TYPE, "vnd.wap.wml");
    public static final com.google.common.net.MediaType XML_UTF_8 = createConstantUtf8(TEXT_TYPE, "xml");
    public static final com.google.common.net.MediaType VTT_UTF_8 = createConstantUtf8(TEXT_TYPE, "vtt");
    public static final com.google.common.net.MediaType BMP = createConstant(IMAGE_TYPE, "bmp");
    public static final com.google.common.net.MediaType CRW = createConstant(IMAGE_TYPE, "x-canon-crw");
    public static final com.google.common.net.MediaType GIF = createConstant(IMAGE_TYPE, "gif");
    public static final com.google.common.net.MediaType ICO = createConstant(IMAGE_TYPE, "vnd.microsoft.icon");
    public static final com.google.common.net.MediaType JPEG = createConstant(IMAGE_TYPE, "jpeg");
    public static final com.google.common.net.MediaType PNG = createConstant(IMAGE_TYPE, "png");
    public static final com.google.common.net.MediaType PSD = createConstant(IMAGE_TYPE, "vnd.adobe.photoshop");
    public static final com.google.common.net.MediaType SVG_UTF_8 = createConstantUtf8(IMAGE_TYPE, "svg+xml");
    public static final com.google.common.net.MediaType TIFF = createConstant(IMAGE_TYPE, "tiff");
    public static final com.google.common.net.MediaType WEBP = createConstant(IMAGE_TYPE, "webp");
    public static final com.google.common.net.MediaType HEIF = createConstant(IMAGE_TYPE, "heif");
    public static final com.google.common.net.MediaType JP2K = createConstant(IMAGE_TYPE, "jp2");
    public static final com.google.common.net.MediaType MP4_AUDIO = createConstant("audio", "mp4");
    public static final com.google.common.net.MediaType MPEG_AUDIO = createConstant("audio", "mpeg");
    public static final com.google.common.net.MediaType OGG_AUDIO = createConstant("audio", "ogg");
    public static final com.google.common.net.MediaType WEBM_AUDIO = createConstant("audio", "webm");
    public static final com.google.common.net.MediaType L16_AUDIO = createConstant("audio", "l16");
    public static final com.google.common.net.MediaType L24_AUDIO = createConstant("audio", "l24");
    public static final com.google.common.net.MediaType BASIC_AUDIO = createConstant("audio", "basic");
    public static final com.google.common.net.MediaType AAC_AUDIO = createConstant("audio", "aac");
    public static final com.google.common.net.MediaType VORBIS_AUDIO = createConstant("audio", "vorbis");
    public static final com.google.common.net.MediaType WMA_AUDIO = createConstant("audio", "x-ms-wma");
    public static final com.google.common.net.MediaType WAX_AUDIO = createConstant("audio", "x-ms-wax");
    public static final com.google.common.net.MediaType VND_REAL_AUDIO = createConstant("audio", "vnd.rn-realaudio");
    public static final com.google.common.net.MediaType VND_WAVE_AUDIO = createConstant("audio", "vnd.wave");
    public static final com.google.common.net.MediaType MP4_VIDEO = createConstant(VIDEO_TYPE, "mp4");
    public static final com.google.common.net.MediaType MPEG_VIDEO = createConstant(VIDEO_TYPE, "mpeg");
    public static final com.google.common.net.MediaType OGG_VIDEO = createConstant(VIDEO_TYPE, "ogg");
    public static final com.google.common.net.MediaType QUICKTIME = createConstant(VIDEO_TYPE, "quicktime");
    public static final com.google.common.net.MediaType WEBM_VIDEO = createConstant(VIDEO_TYPE, "webm");
    public static final com.google.common.net.MediaType WMV = createConstant(VIDEO_TYPE, "x-ms-wmv");
    public static final com.google.common.net.MediaType FLV_VIDEO = createConstant(VIDEO_TYPE, "x-flv");
    public static final com.google.common.net.MediaType THREE_GPP_VIDEO = createConstant(VIDEO_TYPE, "3gpp");
    public static final com.google.common.net.MediaType THREE_GPP2_VIDEO = createConstant(VIDEO_TYPE, "3gpp2");
    public static final com.google.common.net.MediaType APPLICATION_XML_UTF_8 = createConstantUtf8(APPLICATION_TYPE, "xml");
    public static final com.google.common.net.MediaType ATOM_UTF_8 = createConstantUtf8(APPLICATION_TYPE, "atom+xml");
    public static final com.google.common.net.MediaType BZIP2 = createConstant(APPLICATION_TYPE, "x-bzip2");
    public static final com.google.common.net.MediaType DART_UTF_8 = createConstantUtf8(APPLICATION_TYPE, "dart");
    public static final com.google.common.net.MediaType APPLE_PASSBOOK = createConstant(APPLICATION_TYPE, "vnd.apple.pkpass");
    public static final com.google.common.net.MediaType EOT = createConstant(APPLICATION_TYPE, "vnd.ms-fontobject");
    public static final com.google.common.net.MediaType EPUB = createConstant(APPLICATION_TYPE, "epub+zip");
    public static final com.google.common.net.MediaType FORM_DATA = createConstant(APPLICATION_TYPE, "x-www-form-urlencoded");
    public static final com.google.common.net.MediaType KEY_ARCHIVE = createConstant(APPLICATION_TYPE, "pkcs12");
    public static final com.google.common.net.MediaType APPLICATION_BINARY = createConstant(APPLICATION_TYPE, "binary");
    public static final com.google.common.net.MediaType GEO_JSON = createConstant(APPLICATION_TYPE, "geo+json");
    public static final com.google.common.net.MediaType GZIP = createConstant(APPLICATION_TYPE, "x-gzip");
    public static final com.google.common.net.MediaType HAL_JSON = createConstant(APPLICATION_TYPE, "hal+json");
    public static final com.google.common.net.MediaType JAVASCRIPT_UTF_8 = createConstantUtf8(APPLICATION_TYPE, "javascript");
    public static final com.google.common.net.MediaType JOSE = createConstant(APPLICATION_TYPE, "jose");
    public static final com.google.common.net.MediaType JOSE_JSON = createConstant(APPLICATION_TYPE, "jose+json");
    public static final com.google.common.net.MediaType JSON_UTF_8 = createConstantUtf8(APPLICATION_TYPE, "json");
    public static final com.google.common.net.MediaType MANIFEST_JSON_UTF_8 = createConstantUtf8(APPLICATION_TYPE, "manifest+json");
    public static final com.google.common.net.MediaType KML = createConstant(APPLICATION_TYPE, "vnd.google-earth.kml+xml");
    public static final com.google.common.net.MediaType KMZ = createConstant(APPLICATION_TYPE, "vnd.google-earth.kmz");
    public static final com.google.common.net.MediaType MBOX = createConstant(APPLICATION_TYPE, "mbox");
    public static final com.google.common.net.MediaType APPLE_MOBILE_CONFIG = createConstant(APPLICATION_TYPE, "x-apple-aspen-config");
    public static final com.google.common.net.MediaType MICROSOFT_EXCEL = createConstant(APPLICATION_TYPE, "vnd.ms-excel");
    public static final com.google.common.net.MediaType MICROSOFT_OUTLOOK = createConstant(APPLICATION_TYPE, "vnd.ms-outlook");
    public static final com.google.common.net.MediaType MICROSOFT_POWERPOINT = createConstant(APPLICATION_TYPE, "vnd.ms-powerpoint");
    public static final com.google.common.net.MediaType MICROSOFT_WORD = createConstant(APPLICATION_TYPE, "msword");
    public static final com.google.common.net.MediaType MEDIA_PRESENTATION_DESCRIPTION = createConstant(APPLICATION_TYPE, "dash+xml");
    public static final com.google.common.net.MediaType WASM_APPLICATION = createConstant(APPLICATION_TYPE, "wasm");
    public static final com.google.common.net.MediaType NACL_APPLICATION = createConstant(APPLICATION_TYPE, "x-nacl");
    public static final com.google.common.net.MediaType NACL_PORTABLE_APPLICATION = createConstant(APPLICATION_TYPE, "x-pnacl");
    public static final com.google.common.net.MediaType OCTET_STREAM = createConstant(APPLICATION_TYPE, "octet-stream");
    public static final com.google.common.net.MediaType OGG_CONTAINER = createConstant(APPLICATION_TYPE, "ogg");
    public static final com.google.common.net.MediaType OOXML_DOCUMENT = createConstant(APPLICATION_TYPE, "vnd.openxmlformats-officedocument.wordprocessingml.document");
    public static final com.google.common.net.MediaType OOXML_PRESENTATION = createConstant(APPLICATION_TYPE, "vnd.openxmlformats-officedocument.presentationml.presentation");
    public static final com.google.common.net.MediaType OOXML_SHEET = createConstant(APPLICATION_TYPE, "vnd.openxmlformats-officedocument.spreadsheetml.sheet");
    public static final com.google.common.net.MediaType OPENDOCUMENT_GRAPHICS = createConstant(APPLICATION_TYPE, "vnd.oasis.opendocument.graphics");
    public static final com.google.common.net.MediaType OPENDOCUMENT_PRESENTATION = createConstant(APPLICATION_TYPE, "vnd.oasis.opendocument.presentation");
    public static final com.google.common.net.MediaType OPENDOCUMENT_SPREADSHEET = createConstant(APPLICATION_TYPE, "vnd.oasis.opendocument.spreadsheet");
    public static final com.google.common.net.MediaType OPENDOCUMENT_TEXT = createConstant(APPLICATION_TYPE, "vnd.oasis.opendocument.text");
    public static final com.google.common.net.MediaType OPENSEARCH_DESCRIPTION_UTF_8 = createConstantUtf8(APPLICATION_TYPE, "opensearchdescription+xml");
    public static final com.google.common.net.MediaType PDF = createConstant(APPLICATION_TYPE, "pdf");
    public static final com.google.common.net.MediaType POSTSCRIPT = createConstant(APPLICATION_TYPE, "postscript");
    public static final com.google.common.net.MediaType PROTOBUF = createConstant(APPLICATION_TYPE, "protobuf");
    public static final com.google.common.net.MediaType RDF_XML_UTF_8 = createConstantUtf8(APPLICATION_TYPE, "rdf+xml");
    public static final com.google.common.net.MediaType RTF_UTF_8 = createConstantUtf8(APPLICATION_TYPE, "rtf");
    public static final com.google.common.net.MediaType SFNT = createConstant(APPLICATION_TYPE, "font-sfnt");
    public static final com.google.common.net.MediaType SHOCKWAVE_FLASH = createConstant(APPLICATION_TYPE, "x-shockwave-flash");
    public static final com.google.common.net.MediaType SKETCHUP = createConstant(APPLICATION_TYPE, "vnd.sketchup.skp");
    public static final com.google.common.net.MediaType SOAP_XML_UTF_8 = createConstantUtf8(APPLICATION_TYPE, "soap+xml");
    public static final com.google.common.net.MediaType TAR = createConstant(APPLICATION_TYPE, "x-tar");
    public static final com.google.common.net.MediaType WOFF = createConstant(APPLICATION_TYPE, "font-woff");
    public static final com.google.common.net.MediaType WOFF2 = createConstant(APPLICATION_TYPE, "font-woff2");
    public static final com.google.common.net.MediaType XHTML_UTF_8 = createConstantUtf8(APPLICATION_TYPE, "xhtml+xml");
    public static final com.google.common.net.MediaType XRD_UTF_8 = createConstantUtf8(APPLICATION_TYPE, "xrd+xml");
    public static final com.google.common.net.MediaType ZIP = createConstant(APPLICATION_TYPE, "zip");
    public static final com.google.common.net.MediaType FONT_COLLECTION = createConstant(FONT_TYPE, "collection");
    public static final com.google.common.net.MediaType FONT_OTF = createConstant(FONT_TYPE, "otf");
    public static final com.google.common.net.MediaType FONT_SFNT = createConstant(FONT_TYPE, "sfnt");
    public static final com.google.common.net.MediaType FONT_TTF = createConstant(FONT_TYPE, "ttf");
    public static final com.google.common.net.MediaType FONT_WOFF = createConstant(FONT_TYPE, "woff");
    public static final com.google.common.net.MediaType FONT_WOFF2 = createConstant(FONT_TYPE, "woff2");
    private static final com.google.common.base.Joiner.MapJoiner PARAMETER_JOINER = com.google.common.base.Joiner.on("; ").withKeyValueSeparator("=");

    public com.google.common.collect.ImmutableListMultimap<java.lang.String, java.lang.String> parameters() {
        return this.parameters;
    }

    public java.lang.String subtype() {
        return this.subtype;
    }

    public java.lang.String type() {
        return this.type;
    }

    private static com.google.common.net.MediaType createConstant(java.lang.String str, java.lang.String str2) {
        com.google.common.net.MediaType mediaTypeAddKnownType = addKnownType(new com.google.common.net.MediaType(str, str2, com.google.common.collect.ImmutableListMultimap.of()));
        mediaTypeAddKnownType.parsedCharset = com.google.common.base.Optional.absent();
        return mediaTypeAddKnownType;
    }

    private static com.google.common.net.MediaType createConstantUtf8(java.lang.String str, java.lang.String str2) {
        com.google.common.net.MediaType mediaTypeAddKnownType = addKnownType(new com.google.common.net.MediaType(str, str2, UTF_8_CONSTANT_PARAMETERS));
        mediaTypeAddKnownType.parsedCharset = com.google.common.base.Optional.of(com.google.common.base.Charsets.UTF_8);
        return mediaTypeAddKnownType;
    }

    private static com.google.common.net.MediaType addKnownType(com.google.common.net.MediaType mediaType) {
        KNOWN_TYPES.put(mediaType, mediaType);
        return mediaType;
    }

    private MediaType(java.lang.String str, java.lang.String str2, com.google.common.collect.ImmutableListMultimap<java.lang.String, java.lang.String> immutableListMultimap) {
        this.type = str;
        this.subtype = str2;
        this.parameters = immutableListMultimap;
    }

    private java.util.Map<java.lang.String, com.google.common.collect.ImmutableMultiset<java.lang.String>> parametersAsMap() {
        return com.google.common.collect.Maps.transformValues(this.parameters.asMap(), new com.google.common.base.Function() { // from class: com.google.common.net.MediaType$$ExternalSyntheticLambda0
            @Override // com.google.common.base.Function
            public final java.lang.Object apply(java.lang.Object obj) {
                return com.google.common.collect.ImmutableMultiset.copyOf((java.util.Collection) obj);
            }
        });
    }

    public com.google.common.base.Optional<java.nio.charset.Charset> charset() {
        com.google.common.base.Optional<java.nio.charset.Charset> optionalAbsent = this.parsedCharset;
        if (optionalAbsent == null) {
            optionalAbsent = com.google.common.base.Optional.absent();
            com.google.common.collect.UnmodifiableIterator<java.lang.String> it = this.parameters.get(CHARSET_ATTRIBUTE).iterator();
            java.lang.String str = null;
            while (it.hasNext()) {
                java.lang.String next = it.next();
                if (str == null) {
                    optionalAbsent = com.google.common.base.Optional.of(java.nio.charset.Charset.forName(next));
                    str = next;
                } else if (!str.equals(next)) {
                    throw new java.lang.IllegalStateException(new java.lang.StringBuilder(java.lang.String.valueOf(str).length() + 35 + java.lang.String.valueOf(next).length()).append("Multiple charset values defined: ").append(str).append(", ").append(next).toString());
                }
            }
            this.parsedCharset = optionalAbsent;
        }
        return optionalAbsent;
    }

    public com.google.common.net.MediaType withoutParameters() {
        return this.parameters.isEmpty() ? this : create(this.type, this.subtype);
    }

    public com.google.common.net.MediaType withParameters(com.google.common.collect.Multimap<java.lang.String, java.lang.String> multimap) {
        return create(this.type, this.subtype, multimap);
    }

    public com.google.common.net.MediaType withParameters(java.lang.String str, java.lang.Iterable<java.lang.String> iterable) {
        com.google.common.base.Preconditions.checkNotNull(str);
        com.google.common.base.Preconditions.checkNotNull(iterable);
        java.lang.String strNormalizeToken = normalizeToken(str);
        com.google.common.collect.ImmutableListMultimap.Builder builder = com.google.common.collect.ImmutableListMultimap.builder();
        com.google.common.collect.UnmodifiableIterator<java.util.Map.Entry<java.lang.String, java.lang.String>> it = this.parameters.entries().iterator();
        while (it.hasNext()) {
            java.util.Map.Entry<java.lang.String, java.lang.String> next = it.next();
            java.lang.String key = next.getKey();
            if (!strNormalizeToken.equals(key)) {
                builder.put(key, next.getValue());
            }
        }
        java.util.Iterator<java.lang.String> it2 = iterable.iterator();
        while (it2.hasNext()) {
            builder.put(strNormalizeToken, normalizeParameterValue(strNormalizeToken, it2.next()));
        }
        com.google.common.net.MediaType mediaType = new com.google.common.net.MediaType(this.type, this.subtype, builder.build());
        if (!strNormalizeToken.equals(CHARSET_ATTRIBUTE)) {
            mediaType.parsedCharset = this.parsedCharset;
        }
        return (com.google.common.net.MediaType) com.google.common.base.MoreObjects.firstNonNull(KNOWN_TYPES.get(mediaType), mediaType);
    }

    public com.google.common.net.MediaType withParameter(java.lang.String str, java.lang.String str2) {
        return withParameters(str, com.google.common.collect.ImmutableSet.of(str2));
    }

    public com.google.common.net.MediaType withCharset(java.nio.charset.Charset charset) {
        com.google.common.base.Preconditions.checkNotNull(charset);
        com.google.common.net.MediaType mediaTypeWithParameter = withParameter(CHARSET_ATTRIBUTE, charset.name());
        mediaTypeWithParameter.parsedCharset = com.google.common.base.Optional.of(charset);
        return mediaTypeWithParameter;
    }

    public boolean hasWildcard() {
        return "*".equals(this.type) || "*".equals(this.subtype);
    }

    public boolean is(com.google.common.net.MediaType mediaType) {
        return (mediaType.type.equals("*") || mediaType.type.equals(this.type)) && (mediaType.subtype.equals("*") || mediaType.subtype.equals(this.subtype)) && this.parameters.entries().containsAll(mediaType.parameters.entries());
    }

    public static com.google.common.net.MediaType create(java.lang.String str, java.lang.String str2) {
        com.google.common.net.MediaType mediaTypeCreate = create(str, str2, com.google.common.collect.ImmutableListMultimap.of());
        mediaTypeCreate.parsedCharset = com.google.common.base.Optional.absent();
        return mediaTypeCreate;
    }

    private static com.google.common.net.MediaType create(java.lang.String str, java.lang.String str2, com.google.common.collect.Multimap<java.lang.String, java.lang.String> multimap) {
        com.google.common.base.Preconditions.checkNotNull(str);
        com.google.common.base.Preconditions.checkNotNull(str2);
        com.google.common.base.Preconditions.checkNotNull(multimap);
        java.lang.String strNormalizeToken = normalizeToken(str);
        java.lang.String strNormalizeToken2 = normalizeToken(str2);
        com.google.common.base.Preconditions.checkArgument(!"*".equals(strNormalizeToken) || "*".equals(strNormalizeToken2), "A wildcard type cannot be used with a non-wildcard subtype");
        com.google.common.collect.ImmutableListMultimap.Builder builder = com.google.common.collect.ImmutableListMultimap.builder();
        for (java.util.Map.Entry<java.lang.String, java.lang.String> entry : multimap.entries()) {
            java.lang.String strNormalizeToken3 = normalizeToken(entry.getKey());
            builder.put(strNormalizeToken3, normalizeParameterValue(strNormalizeToken3, entry.getValue()));
        }
        com.google.common.net.MediaType mediaType = new com.google.common.net.MediaType(strNormalizeToken, strNormalizeToken2, builder.build());
        return (com.google.common.net.MediaType) com.google.common.base.MoreObjects.firstNonNull(KNOWN_TYPES.get(mediaType), mediaType);
    }

    static com.google.common.net.MediaType createApplicationType(java.lang.String str) {
        return create(APPLICATION_TYPE, str);
    }

    static com.google.common.net.MediaType createAudioType(java.lang.String str) {
        return create("audio", str);
    }

    static com.google.common.net.MediaType createFontType(java.lang.String str) {
        return create(FONT_TYPE, str);
    }

    static com.google.common.net.MediaType createImageType(java.lang.String str) {
        return create(IMAGE_TYPE, str);
    }

    static com.google.common.net.MediaType createTextType(java.lang.String str) {
        return create(TEXT_TYPE, str);
    }

    static com.google.common.net.MediaType createVideoType(java.lang.String str) {
        return create(VIDEO_TYPE, str);
    }

    private static java.lang.String normalizeToken(java.lang.String str) {
        com.google.common.base.Preconditions.checkArgument(TOKEN_MATCHER.matchesAllOf(str));
        com.google.common.base.Preconditions.checkArgument(!str.isEmpty());
        return com.google.common.base.Ascii.toLowerCase(str);
    }

    private static java.lang.String normalizeParameterValue(java.lang.String str, java.lang.String str2) {
        com.google.common.base.Preconditions.checkNotNull(str2);
        com.google.common.base.Preconditions.checkArgument(com.google.common.base.CharMatcher.ascii().matchesAllOf(str2), "parameter values must be ASCII: %s", str2);
        return CHARSET_ATTRIBUTE.equals(str) ? com.google.common.base.Ascii.toLowerCase(str2) : str2;
    }

    public static com.google.common.net.MediaType parse(java.lang.String str) {
        java.lang.String strConsumeToken;
        com.google.common.base.Preconditions.checkNotNull(str);
        com.google.common.net.MediaType.Tokenizer tokenizer = new com.google.common.net.MediaType.Tokenizer(str);
        try {
            com.google.common.base.CharMatcher charMatcher = TOKEN_MATCHER;
            java.lang.String strConsumeToken2 = tokenizer.consumeToken(charMatcher);
            tokenizer.consumeCharacter('/');
            java.lang.String strConsumeToken3 = tokenizer.consumeToken(charMatcher);
            com.google.common.collect.ImmutableListMultimap.Builder builder = com.google.common.collect.ImmutableListMultimap.builder();
            while (tokenizer.hasMore()) {
                com.google.common.base.CharMatcher charMatcher2 = LINEAR_WHITE_SPACE;
                tokenizer.consumeTokenIfPresent(charMatcher2);
                tokenizer.consumeCharacter(';');
                tokenizer.consumeTokenIfPresent(charMatcher2);
                com.google.common.base.CharMatcher charMatcher3 = TOKEN_MATCHER;
                java.lang.String strConsumeToken4 = tokenizer.consumeToken(charMatcher3);
                tokenizer.consumeCharacter('=');
                if ('\"' == tokenizer.previewChar()) {
                    tokenizer.consumeCharacter(kotlin.text.Typography.quote);
                    java.lang.StringBuilder sb = new java.lang.StringBuilder();
                    while ('\"' != tokenizer.previewChar()) {
                        if ('\\' == tokenizer.previewChar()) {
                            tokenizer.consumeCharacter('\\');
                            sb.append(tokenizer.consumeCharacter(com.google.common.base.CharMatcher.ascii()));
                        } else {
                            sb.append(tokenizer.consumeToken(QUOTED_TEXT_MATCHER));
                        }
                    }
                    strConsumeToken = sb.toString();
                    tokenizer.consumeCharacter(kotlin.text.Typography.quote);
                } else {
                    strConsumeToken = tokenizer.consumeToken(charMatcher3);
                }
                builder.put(strConsumeToken4, strConsumeToken);
            }
            return create(strConsumeToken2, strConsumeToken3, builder.build());
        } catch (java.lang.IllegalStateException e) {
            throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(java.lang.String.valueOf(str).length() + 18).append("Could not parse '").append(str).append("'").toString(), e);
        }
    }

    private static final class Tokenizer {
        final java.lang.String input;
        int position = 0;

        Tokenizer(java.lang.String str) {
            this.input = str;
        }

        java.lang.String consumeTokenIfPresent(com.google.common.base.CharMatcher charMatcher) {
            com.google.common.base.Preconditions.checkState(hasMore());
            int i = this.position;
            this.position = charMatcher.negate().indexIn(this.input, i);
            return hasMore() ? this.input.substring(i, this.position) : this.input.substring(i);
        }

        java.lang.String consumeToken(com.google.common.base.CharMatcher charMatcher) {
            int i = this.position;
            java.lang.String strConsumeTokenIfPresent = consumeTokenIfPresent(charMatcher);
            com.google.common.base.Preconditions.checkState(this.position != i);
            return strConsumeTokenIfPresent;
        }

        char consumeCharacter(com.google.common.base.CharMatcher charMatcher) {
            com.google.common.base.Preconditions.checkState(hasMore());
            char cPreviewChar = previewChar();
            com.google.common.base.Preconditions.checkState(charMatcher.matches(cPreviewChar));
            this.position++;
            return cPreviewChar;
        }

        char consumeCharacter(char c) {
            com.google.common.base.Preconditions.checkState(hasMore());
            com.google.common.base.Preconditions.checkState(previewChar() == c);
            this.position++;
            return c;
        }

        char previewChar() {
            com.google.common.base.Preconditions.checkState(hasMore());
            return this.input.charAt(this.position);
        }

        boolean hasMore() {
            int i = this.position;
            return i >= 0 && i < this.input.length();
        }
    }

    public boolean equals(@javax.annotation.CheckForNull java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof com.google.common.net.MediaType)) {
            return false;
        }
        com.google.common.net.MediaType mediaType = (com.google.common.net.MediaType) obj;
        return this.type.equals(mediaType.type) && this.subtype.equals(mediaType.subtype) && parametersAsMap().equals(mediaType.parametersAsMap());
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode = com.google.common.base.Objects.hashCode(this.type, this.subtype, parametersAsMap());
        this.hashCode = iHashCode;
        return iHashCode;
    }

    public java.lang.String toString() {
        java.lang.String str = this.toString;
        if (str != null) {
            return str;
        }
        java.lang.String strComputeToString = computeToString();
        this.toString = strComputeToString;
        return strComputeToString;
    }

    private java.lang.String computeToString() {
        java.lang.StringBuilder sbAppend = new java.lang.StringBuilder().append(this.type).append('/').append(this.subtype);
        if (!this.parameters.isEmpty()) {
            sbAppend.append("; ");
            PARAMETER_JOINER.appendTo(sbAppend, com.google.common.collect.Multimaps.transformValues((com.google.common.collect.ListMultimap) this.parameters, new com.google.common.base.Function() { // from class: com.google.common.net.MediaType$$ExternalSyntheticLambda1
                @Override // com.google.common.base.Function
                public final java.lang.Object apply(java.lang.Object obj) {
                    return com.google.common.net.MediaType.lambda$computeToString$0((java.lang.String) obj);
                }
            }).entries());
        }
        return sbAppend.toString();
    }

    static /* synthetic */ java.lang.String lambda$computeToString$0(java.lang.String str) {
        return (!TOKEN_MATCHER.matchesAllOf(str) || str.isEmpty()) ? escapeAndQuote(str) : str;
    }

    private static java.lang.String escapeAndQuote(java.lang.String str) {
        java.lang.StringBuilder sbAppend = new java.lang.StringBuilder(str.length() + 16).append(kotlin.text.Typography.quote);
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\r' || cCharAt == '\\' || cCharAt == '\"') {
                sbAppend.append('\\');
            }
            sbAppend.append(cCharAt);
        }
        return sbAppend.append(kotlin.text.Typography.quote).toString();
    }
}
