# -*- coding: utf-8 -*-
"""Generate THIRD_PARTY_NOTICES.md from the dependency locks (roadmap D26, D27, P0.1, P0.2).

Sources of truth:
  locks/host-api-aars.lock          staged AutoJs6 host contract AARs (libs/*.aar)
  locks/runtime-dependencies.lock   Maven artifacts of the release runtime classpath, written by
                                    `gradlew :app:writeRuntimeDependencyLock` and enforced by
                                    `:app:verifyRuntimeDependencyLock` (run by `check` and release builds)
  locks/poi-shaded-modules.lock     Maven modules merged into libs/poi-shaded-<version>.jar, written by
                                    `gradlew :poi-shaded:writePoiShadedModulesLock` and enforced by
                                    `:poi-shaded:verifyPoiShadedModulesLock`
  locks/sods-shaded-modules.lock    Maven modules merged into libs/sods-shaded-<version>.jar (roadmap D244), written by
                                    `gradlew :sods-shaded:writeSodsShadedModulesLock` and enforced by
                                    `:sods-shaded:verifySodsShadedModulesLock`

Every locked Maven artifact must match one entry of FAMILIES, POI_FAMILIES or SODS_FAMILIES (source and license); an unmatched
artifact fails the generator, so a new dependency cannot ship without a reviewed license entry. NOTICE_TEXTS holds
the NOTICE files the locked artifacts carry (every Apache Software Foundation module of the POI line has one) and
LICENSE_TEXTS the license texts that must travel with the APK (MIT, BSD-2-Clause and BSD-3-Clause).

Usage:
  py .python/generate_third_party_notices.py            rewrite THIRD_PARTY_NOTICES.md
  py .python/generate_third_party_notices.py --check    verify it matches the locks (CI gate, writes nothing)

Exit protocol: prints NOTICES_OK on success, NOTICES_ERROR <reason> on failure (exit code 1).
"""

from __future__ import annotations

import argparse
import sys
from dataclasses import dataclass
from pathlib import Path
from typing import Callable

OUTPUT = "THIRD_PARTY_NOTICES.md"
HOST_LOCK = "locks/host-api-aars.lock"
RUNTIME_LOCK = "locks/runtime-dependencies.lock"
POI_LOCK = "locks/poi-shaded-modules.lock"
SODS_LOCK = "locks/sods-shaded-modules.lock"
POI_RELOCATION_PREFIX = "io.github.supermonster003.shaded"
HOST_REPOSITORY = "https://github.com/SuperMonster003/AutoJs6"
ANDROIDX_SOURCE = "https://android.googlesource.com/platform/frameworks/support/"
NATIVE_ARTIFACT = "androidx.graphics:graphics-path"
NATIVE_ABIS = ("arm64-v8a", "armeabi-v7a", "x86_64", "x86")


class NoticesError(Exception):
    pass


@dataclass(frozen=True)
class Family:
    title: str
    source: str
    license: str
    matches: Callable[[str, str], bool]


def group_is(*groups: str) -> Callable[[str, str], bool]:
    return lambda group, artifact: group in groups


def group_starts(prefix: str) -> Callable[[str, str], bool]:
    return lambda group, artifact: group.startswith(prefix)


def artifact_starts(group_name: str, prefix: str) -> Callable[[str, str], bool]:
    return lambda group, artifact: group == group_name and artifact.startswith(prefix)


# Release runtime classpath (locks/runtime-dependencies.lock). First match wins.
# zh-CN: release 运行时类路径 (locks/runtime-dependencies.lock). 按顺序匹配, 先匹配者生效.
FAMILIES: tuple[Family, ...] = (
    Family("Jetpack Compose", ANDROIDX_SOURCE, "Apache-2.0", group_starts("androidx.compose.")),
    Family("Other AndroidX libraries", ANDROIDX_SOURCE, "Apache-2.0", group_starts("androidx.")),
    Family("Kotlin standard library", "https://github.com/JetBrains/kotlin", "Apache-2.0", group_is("org.jetbrains.kotlin")),
    Family("Kotlin coroutines", "https://github.com/Kotlin/kotlinx.coroutines", "Apache-2.0",
           artifact_starts("org.jetbrains.kotlinx", "kotlinx-coroutines-")),
    Family("Kotlin serialization", "https://github.com/Kotlin/kotlinx.serialization", "Apache-2.0",
           artifact_starts("org.jetbrains.kotlinx", "kotlinx-serialization-")),
    Family("JetBrains Java annotations", "https://github.com/JetBrains/java-annotations", "Apache-2.0",
           group_is("org.jetbrains")),
    Family("Guava", "https://github.com/google/guava", "Apache-2.0", group_is("com.google.guava")),
    Family("JSpecify annotations", "https://github.com/jspecify/jspecify", "Apache-2.0", group_is("org.jspecify")),
    # The theme accent of the plugin screens (standalone settings specification section 6): MaterialKolor's Kotlin
    # port is MIT, its sources keep the Apache-2.0 headers of Google's material-color-utilities.
    # zh-CN: 插件界面的主题色 (独立设置规范第 6 节): MaterialKolor 的 Kotlin 移植为 MIT, 源码保留 Google
    # material-color-utilities 的 Apache-2.0 文件头.
    Family("Material Color Utilities, Kotlin port by MaterialKolor", "https://github.com/jordond/materialkolor",
           "MIT (port), Apache-2.0 (code from Google's material-color-utilities)", group_is("com.materialkolor")),
    Family("Poko annotations", "https://github.com/drewhamilton/Poko", "Apache-2.0", group_is("dev.drewhamilton.poko")),
    # CSV encoding detection (roadmap D16). Tri-licensed; the plugin uses it under MPL-1.1, whose section 3.2 is met by
    # the source location given here.
    # zh-CN: CSV 编码检测 (路线图 D16). 三重许可, 插件按 MPL-1.1 使用, 其第 3.2 条由此处给出的源码位置满足.
    Family("juniversalchardet", "https://github.com/albfernandez/juniversalchardet",
           "MPL-1.1 (chosen from MPL-1.1, GPL-3.0 and LGPL-3.0)", group_is("com.github.albfernandez")),
)

# Modules merged into libs/poi-shaded-<version>.jar (locks/poi-shaded-modules.lock). First match wins.
# zh-CN: 合并进 libs/poi-shaded-<version>.jar 的模块 (locks/poi-shaded-modules.lock). 按顺序匹配, 先匹配者生效.
POI_FAMILIES: tuple[Family, ...] = (
    Family("Apache POI", "https://poi.apache.org/", "Apache-2.0", group_is("org.apache.poi")),
    Family("Apache XMLBeans", "https://xmlbeans.apache.org/", "Apache-2.0", group_is("org.apache.xmlbeans")),
    Family("Apache Commons", "https://commons.apache.org/", "Apache-2.0",
           group_is("org.apache.commons", "commons-codec", "commons-io")),
    Family("Apache Log4j API", "https://logging.apache.org/log4j/2.x/", "Apache-2.0", group_is("org.apache.logging.log4j")),
    Family("SparseBitSet", "https://github.com/brettwooldridge/SparseBitSet", "Apache-2.0", group_is("com.zaxxer")),
    Family("curvesapi", "https://github.com/virtuald/curvesapi", "BSD-3-Clause", group_is("com.github.virtuald")),
    Family("Aalto XML processor", "https://github.com/FasterXML/aalto-xml", "Apache-2.0", group_is("com.fasterxml")),
    Family("Stax2 API", "https://github.com/FasterXML/stax2-api", "BSD-2-Clause", group_is("org.codehaus.woodstox")),
    Family("StAX API 1.0.1", "https://repo1.maven.org/maven2/stax/stax-api/1.0.1/ (project site stax.codehaus.org is gone)",
           "Apache-2.0", group_is("stax")),
)


def apache_module(coordinate: str) -> bool:
    group = coordinate.split(":", 1)[0]
    return group.startswith("org.apache.") or group in ("commons-codec", "commons-io")


ASF_NOTICE_FOOTER = """This product includes software developed at
The Apache Software Foundation (https://www.apache.org/)."""


def commons_notice(name: str, years: str) -> str:
    return f"Apache Commons {name}\nCopyright {years} The Apache Software Foundation\n\n{ASF_NOTICE_FOOTER}"


POI_NOTICE = """Apache POI
Copyright 2003-2025 The Apache Software Foundation

This product includes software developed at
The Apache Software Foundation (https://www.apache.org/).

This product contains parts that were originally based on software from BEA.
Copyright (c) 2000-2003, BEA Systems, <http://www.bea.com/> (dead link),
which was acquired by Oracle Corporation in 2008.
<http://www.oracle.com/us/corporate/Acquisitions/bea/index.html>
<https://en.wikipedia.org/wiki/BEA_Systems>
Note: The ASF Secretary has on hand a Software Grant Agreement (SGA) from
BEA Systems, Inc. dated 9 Sep 2003 for XMLBeans signed by their EVP/CFO.

This product contains W3C XML Schema documents. Copyright 2001-2003 (c)
World Wide Web Consortium (Massachusetts Institute of Technology, European
Research Consortium for Informatics and Mathematics, Keio University)

This product contains the chunks_parse_cmds.tbl file from the vsdump program.
Copyright (C) 2006-2007 Valek Filippov (frob@df.ru)

This product contains parts of the eID Applet project
<http://eid-applet.googlecode.com> and <https://github.com/e-Contract/eid-applet>.
Copyright (c) 2009-2018
FedICT (federal ICT department of Belgium), e-Contract.be BVBA (https://www.e-contract.be),
Bart Hanssens from FedICT

ExceptionUtils is derived from `scala.util.control.NonFatal` in scala-library
which was released under the Apache 2.0 license.

Copyright (c) 2002-2023 EPFL
Copyright (c) 2011-2023 Lightbend, Inc.

Scala includes software developed at
LAMP/EPFL (https://lamp.epfl.ch/) and
Lightbend, Inc. (https://www.lightbend.com/)."""

# NOTICE files carried by locked artifacts, keyed by `group:artifact` (Apache-2.0 section 4 (d)): `META-INF/NOTICE` or
# `META-INF/NOTICE.txt` of each jar, verbatim. The Android build drops META-INF NOTICE files from the APK, so they are
# reproduced here; artifacts with identical texts are listed together.
# zh-CN: 锁定产物自带的 NOTICE 文件, 键为 `group:artifact` (Apache-2.0 第 4 (d) 条): 各 jar 的 `META-INF/NOTICE` 或
# `META-INF/NOTICE.txt` 原文. Android 构建会从 APK 去掉 META-INF 下的 NOTICE, 因此在此转载; 内容相同的产物合并列出.
NOTICE_TEXTS: dict[str, str] = {
    "org.apache.poi:poi": POI_NOTICE,
    "org.apache.poi:poi-ooxml": POI_NOTICE,
    "org.apache.poi:poi-ooxml-lite": POI_NOTICE,
    "org.apache.xmlbeans:xmlbeans": """   =========================================================================
   ==  NOTICE file corresponding to section 4(d) of the Apache License,   ==
   ==  Version 2.0, in this case for the Apache XmlBeans distribution.    ==
   =========================================================================

   This product includes software developed at
   The Apache Software Foundation (http://www.apache.org/).

   Portions of this software were originally based on the following:
     - software copyright (c) 2000-2003, BEA Systems, <http://www.bea.com/>.
   Note: The ASF Secretary has on hand a Software Grant Agreement (SGA) from
   BEA Systems, Inc. dated 9 Sep 2003 for XMLBeans signed by their EVP/CFO.

   Aside from contributions to the Apache XMLBeans project, this
   software also includes:

    - one or more source files from the Apache Xerces-J and Apache Axis
      products, Copyright (c) 1999-2003 Apache Software Foundation

    - W3C XML Schema documents Copyright 2001-2003 (c) World Wide Web
      Consortium (Massachusetts Institute of Technology, European Research
      Consortium for Informatics and Mathematics, Keio University)

    - resolver.jar from Apache Xml Commons project,
      Copyright (c) 2001-2003 Apache Software Foundation

ExceptionUtils is derived from `scala.util.control.NonFatal` in scala-library
which was released under the Apache 2.0 license.

Copyright (c) 2002-2023 EPFL
Copyright (c) 2011-2023 Lightbend, Inc.

Scala includes software developed at
LAMP/EPFL (https://lamp.epfl.ch/) and
Lightbend, Inc. (https://www.lightbend.com/).""",
    "commons-codec:commons-codec": commons_notice("Codec", "2002-2025"),
    "commons-io:commons-io": commons_notice("IO", "2002-2025"),
    "org.apache.commons:commons-collections4": commons_notice("Collections", "2001-2025"),
    "org.apache.commons:commons-compress": commons_notice("Compress", "2002-2025"),
    "org.apache.commons:commons-lang3": commons_notice("Lang", "2001-2025"),
    "org.apache.commons:commons-math3": """Apache Commons Math
Copyright 2001-2016 The Apache Software Foundation

This product includes software developed at
The Apache Software Foundation (http://www.apache.org/).

This product includes software developed for Orekit by
CS Systèmes d'Information (http://www.c-s.fr/)
Copyright 2010-2012 CS Systèmes d'Information""",
    "org.apache.logging.log4j:log4j-api": """Apache Log4j API
Copyright 1999-2024 The Apache Software Foundation


This product includes software developed at
The Apache Software Foundation (http://www.apache.org/).""",
}

# License texts that must accompany the binary; the Apache-2.0 text of the rest is linked below.
# zh-CN: 必须随二进制分发的许可证全文; 其余 Apache-2.0 的全文见文末链接.
LICENSE_TEXTS: dict[str, str] = {
    "com.materialkolor:material-color-utilities-android": """MaterialKolor (`LICENSE` of tag 4.1.1)

MIT License

Copyright (c) 2025 Jordon de Hoog

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.""",
    "com.github.virtuald:curvesapi": """curvesapi (`license.txt` of https://github.com/virtuald/curvesapi)

Copyright (c) 2005, Graph Builder
All rights reserved.

Redistribution and use in source and binary forms, with or without
modification, are permitted provided that the following conditions
are met:

-Redistributions of source code must retain the above copyright notice,
this list of conditions and the following disclaimer.

-Redistributions in binary form must reproduce the above copyright notice,
this list of conditions and the following disclaimer in the documentation
and/or other materials provided with the distribution.

-Neither the name of Graph Builder nor the names of its contributors may be
used to endorse or promote products derived from this software without
specific prior written permission.

THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS"
AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE
IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE
DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT OWNER OR CONTRIBUTORS BE LIABLE
FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL
DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR
SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER
CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY,
OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE
OF THIS SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.""",
    "org.codehaus.woodstox:stax2-api": """Stax2 API (`META-INF/LICENSE` of stax2-api 4.2.2 names the Simplified BSD License
with <COPYRIGHT HOLDER> = FasterXML.com and <YEAR> = 2010-)

Copyright (c) 2010-, FasterXML.com
All rights reserved.

Redistribution and use in source and binary forms, with or without
modification, are permitted provided that the following conditions are met:

1. Redistributions of source code must retain the above copyright notice,
   this list of conditions and the following disclaimer.

2. Redistributions in binary form must reproduce the above copyright notice,
   this list of conditions and the following disclaimer in the documentation
   and/or other materials provided with the distribution.

THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS"
AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE
IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE
ARE DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT HOLDER OR CONTRIBUTORS BE
LIABLE FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR
CONSEQUENTIAL DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF
SUBSTITUTE GOODS OR SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS
INTERRUPTION) HOWEVER CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN
CONTRACT, STRICT LIABILITY, OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE)
ARISING IN ANY WAY OUT OF THE USE OF THIS SOFTWARE, EVEN IF ADVISED OF THE
POSSIBILITY OF SUCH DAMAGE.""",
}

# Modules merged into libs/sods-shaded-<version>.jar (locks/sods-shaded-modules.lock, roadmap D244). The Unlicense is a
# public domain dedication without conditions, so no license text has to travel with the APK.
# zh-CN: 合并进 libs/sods-shaded-<version>.jar 的模块 (locks/sods-shaded-modules.lock, 路线图 D244). Unlicense 是无条件的公有领域
# 声明, APK 不必附带许可文本.
SODS_FAMILIES: tuple[Family, ...] = (
    Family("SODS", "https://github.com/miachm/SODS", "Unlicense (public domain dedication)", group_is("com.github.miachm.sods")),
)


def read_lock(root: Path, relative: str) -> dict[str, str]:
    """Same rules as `readLock` in app/build.gradle.kts. zh-CN: 规则同 app/build.gradle.kts 的 `readLock`."""
    path = root / relative
    if not path.is_file():
        raise NoticesError(f"missing {relative}")
    entries: dict[str, str] = {}
    for raw in path.read_text(encoding="utf-8").splitlines():
        line = raw.strip()
        if not line or line.startswith("#"):
            continue
        if "=" not in line:
            raise NoticesError(f"malformed line in {relative}: {line}")
        key, value = (part.strip() for part in line.split("=", 1))
        if key in entries:
            raise NoticesError(f"duplicate key in {relative}: {key}")
        entries[key] = value
    if entries.pop("format", None) != "1":
        raise NoticesError(f"unsupported lock format in {relative}")
    return entries


def host_artifacts(root: Path) -> list[str]:
    lock = read_lock(root, HOST_LOCK)
    ids = sorted(key[: -len(".file")] for key in lock if key.endswith(".file"))
    if not ids:
        raise NoticesError(f"{HOST_LOCK} lists no artifacts")
    for artifact_id in ids:
        if lock[f"{artifact_id}.file"] != f"{artifact_id}.aar":
            raise NoticesError(f"{HOST_LOCK}: {artifact_id}.file must be {artifact_id}.aar")
    return ids


def group_families(lock: dict[str, str], relative: str, families: tuple[Family, ...]) -> list[tuple[Family, list[tuple[str, str]]]]:
    grouped: dict[str, list[tuple[str, str]]] = {family.title: [] for family in families}
    for coordinate, version in lock.items():
        parts = coordinate.split(":")
        if len(parts) != 2 or not all(parts) or not version:
            raise NoticesError(f"malformed coordinate in {relative}: {coordinate}={version}")
        family = next((candidate for candidate in families if candidate.matches(*parts)), None)
        if family is None:
            raise NoticesError(f"no license entry for {coordinate}: add it to the families after reviewing its license")
        grouped[family.title].append((coordinate, version))
    return [(family, sorted(grouped[family.title])) for family in families if grouped[family.title]]


def locked_families(root: Path):
    runtime = read_lock(root, RUNTIME_LOCK)
    poi = read_lock(root, POI_LOCK)
    sods = read_lock(root, SODS_LOCK)
    overlap = sorted(set(runtime) & set(poi))
    if overlap:
        raise NoticesError(f"{overlap} are locked both as runtime artifacts and as poi-shaded modules")
    overlap = sorted((set(runtime) | set(poi)) & set(sods))
    if overlap:
        raise NoticesError(f"{overlap} are locked both as sods-shaded modules and elsewhere")
    if "com.github.miachm.sods:SODS" not in sods:
        raise NoticesError(f"{SODS_LOCK} does not lock com.github.miachm.sods:SODS")
    if NATIVE_ARTIFACT not in runtime:
        raise NoticesError(f"{NATIVE_ARTIFACT} is no longer locked: update the native library section and the APK gate")
    if "org.apache.poi:poi" not in poi:
        raise NoticesError(f"{POI_LOCK} does not lock org.apache.poi:poi")
    for key in list(NOTICE_TEXTS) + list(LICENSE_TEXTS):
        if key not in runtime and key not in poi:
            raise NoticesError(f"NOTICE_TEXTS / LICENSE_TEXTS name {key}, which neither lock contains")
    for coordinate in sorted(poi):
        if apache_module(coordinate) and coordinate not in NOTICE_TEXTS:
            raise NoticesError(f"{coordinate} is an Apache Software Foundation module: copy its NOTICE into NOTICE_TEXTS")
    return (
        len(runtime), group_families(runtime, RUNTIME_LOCK, FAMILIES),
        poi, group_families(poi, POI_LOCK, POI_FAMILIES),
        sods, group_families(sods, SODS_LOCK, SODS_FAMILIES),
    )


def family_tables(families) -> list[str]:
    lines: list[str] = []
    for family, modules in families:
        lines += [
            "",
            f"### {family.title}",
            "",
            f"Source: {family.source}. License: {family.license}.",
            "",
            "| Artifact | Version |",
            "| --- | --- |",
        ]
        lines += [f"| `{coordinate}` | {version} |" for coordinate, version in modules]
    return lines


def join_names(names: list[str]) -> str:
    quoted = [f"`{name}`" for name in names]
    return quoted[0] if len(quoted) == 1 else ", ".join(quoted[:-1]) + " and " + quoted[-1]


def render(root: Path) -> str:
    hosts = host_artifacts(root)
    runtime_count, runtime_families, poi, poi_families, sods, sods_families = locked_families(root)
    sods_version = sods["com.github.miachm.sods:SODS"]
    poi_version = poi["org.apache.poi:poi"]
    poi_jar = f"libs/poi-shaded-{poi_version}.jar"
    lines = [
        "# Third-party notices",
        "",
        "3-Tally Sheet is licensed under the Mozilla Public License 2.0 (see `LICENSE`). The APK bundles the",
        "components below; their licenses apply to those components only.",
        "",
        f"This file is generated by `.python/generate_third_party_notices.py` from `{HOST_LOCK}`,",
        f"`{RUNTIME_LOCK}`, `{POI_LOCK}` and `{SODS_LOCK}`; do not edit it by hand. After a",
        "dependency change, run `gradlew :app:writeRuntimeDependencyLock :poi-shaded:writePoiShadedModulesLock",
        ":sods-shaded:writeSodsShadedModulesLock` and then the generator.",
        "",
        "## AutoJs6 host contract libraries",
        "",
        "| Artifact | Source | License |",
        "| --- | --- | --- |",
    ]
    for artifact_id in hosts:
        lines.append(f"| `libs/{artifact_id}.aar` | AutoJs6 host module `plugin-api/{artifact_id}` ({HOST_REPOSITORY}) | MPL-2.0 |")
    lines += [
        "",
        f"Provenance and SHA-256 digests are recorded in `{HOST_LOCK}` and `libs/README.md`.",
        "",
        "## Apache POI and its dependencies",
        "",
        f"The spreadsheet engine is Apache POI {poi_version}. The {len(poi)} Maven modules below (`{POI_LOCK}`) are merged",
        f"into `{poi_jar}` by the `poi-shaded` module of this repository (Shadow), which the CI rebuilds and",
        "compares byte for byte (`libs/poi-shaded.sha256`). The merged jar differs from the original modules as follows:",
        "",
        f"- The StAX API (`javax.xml.stream`, from `stax:stax-api` and referenced by POI, XMLBeans and Aalto XML) is",
        f"  relocated to `{POI_RELOCATION_PREFIX}.javax.xml.stream`, because Android does not provide it; the",
        "  references in the merged classes are rewritten accordingly.",
        "- `org.apache.poi.poifs.nio.CleanerUtil` is replaced by `poi-shaded/src/main/java/org/apache/poi/poifs/nio/CleanerUtil.java`,",
        "  which reports that buffer unmapping is unsupported instead of using `MethodHandle.invokeExact`.",
        "- `org.apache.commons.compress.archivers.zip.ZipArchiveEntry` is replaced by a modified copy of its commons-compress",
        "  1.28.0 source (`poi-shaded/src/main/java/org/apache/commons/compress/archivers/zip/ZipArchiveEntry.java`), which",
        "  keeps the creation, last access and last modified times in its own fields on Android API 24 - 25, where",
        "  `java.util.zip.ZipEntry` lacks the `FileTime` accessors (added in API 26).",
        "- Multi-release class versions, module descriptors, Maven metadata and signature files are left out.",
    ]
    lines += family_tables(poi_families)
    lines += [
        "",
        "## SODS",
        "",
        f"The ods engine is SODS {sods_version}. The module below (`{SODS_LOCK}`) is merged into",
        f"`libs/sods-shaded-{sods_version}.jar` by the `sods-shaded` module of this repository (Shadow), which the CI rebuilds",
        "and compares byte for byte (`libs/sods-shaded.sha256`). The merged jar differs from the original module as follows:",
        "",
        f"- Its references to the StAX API (`javax.xml.stream`) are rewritten to `{POI_RELOCATION_PREFIX}.javax.xml.stream`,",
        "  the package the POI jar above relocates the API to; the API and its Aalto XML implementation come from that jar,",
        "  so this one contains SODS only.",
        "- Eleven classes of package `com.github.miachm.sods` are replaced by modified copies of their SODS source in",
        "  `sods-shaded/src/main/java/com/github/miachm/sods/` (roadmap Q146 (a), D273, D278): `Cell` keeps formulas verbatim",
        "  and keeps the cells of a merge apart when saving, `StylesParser` reads cell borders and wrapping,",
        "  `SettingsParser` and `OdsReader` find the freeze panes by name and after the sheets, `OdsReader` also takes",
        "  pictures from any folder of the package, `ColumnStyle` converts",
        "  points and picas correctly, `OdfEncryption` derives keys with the platform's PBKDF2 where available,",
        "  `SheetParser` keeps the place of skipped repeated rows, applies the default style of each column, reads",
        "  `office:value` as an exact `xsd:double` and takes a percentage or currency without a value as unreadable",
        "  (roadmap P7.4),",
        "  `OdsWritter` with `Compressor` writes the sheet content straight into the package and stores the chart objects",
        "  the plugin writes (roadmap P7.6), and `ConditionalFormat` with `StyleWriter` writes the base cell of a condition",
        "  and orders the parts of a cell style as the ODF schema does. One class is added to the package: `SodsBridge`",
        "  gives the plugin access to package-private parts (reading and building sheets in one pass, conditional format",
        "  conditions, decrypting and encrypting a whole package, charts whose objects the plugin writes, exact",
        "  `xsd:double` numbers for the plugin's streaming reader).",
        "- Module descriptors, Maven metadata and signature files are left out.",
    ]
    lines += family_tables(sods_families)
    lines += [
        "",
        "## Other Maven libraries",
        "",
        f"The release runtime classpath packages {runtime_count} further Maven artifacts (`{RUNTIME_LOCK}`), grouped by",
        "project below. Platform BOMs only align versions and ship nothing.",
    ]
    lines += family_tables(runtime_families)
    abis = ", ".join(NATIVE_ABIS[:-1]) + " and " + NATIVE_ABIS[-1]
    lines += [
        "",
        "## Native libraries",
        "",
        "The plugin has no native code of its own, and Apache POI and its dependencies are pure Java. Jetpack Compose",
        f"UI graphics depends on `{NATIVE_ARTIFACT}` (Apache-2.0, listed above), which packages",
        f"`libandroidx.graphics.path.so` for {abis}. These four files are the only native libraries in",
        "the APK (roadmap D48); the release build checks that they are stored uncompressed and that the 64-bit ones are",
        "aligned to 16 KB pages.",
        "",
        "## Notices and license texts",
        "",
        "The full text of the Apache License 2.0 is available at https://www.apache.org/licenses/LICENSE-2.0 and",
        "the full text of the Mozilla Public License 1.1 at https://www.mozilla.org/en-US/MPL/1.1/.",
    ]
    by_text: dict[str, list[str]] = {}
    for key in sorted(NOTICE_TEXTS):
        by_text.setdefault(NOTICE_TEXTS[key], []).append(key)
    for text, keys in by_text.items():
        verb = "carries" if len(keys) == 1 else "carry"
        lines += ["", f"{join_names(keys)} {verb} the following `NOTICE`:", "", "```text", text, "```"]
    for key, text in sorted(LICENSE_TEXTS.items()):
        lines += ["", f"`{key}` is licensed under the following terms:", "", "```text", text, "```"]
    lines += [
        "",
        "Libraries used only by the debug build (Compose UI tooling), by the spike build (`-PtallySpike`) and by the JVM",
        "and device tests (JUnit, org.json, AndroidX Test, Espresso, Compose UI test) are not part of the release APK.",
        "",
    ]
    return "\n".join(lines)


def parse_arguments(argv: list[str] | None) -> argparse.Namespace:
    parser = argparse.ArgumentParser(description="Generate THIRD_PARTY_NOTICES.md from the dependency locks.")
    parser.add_argument("--check", action="store_true", help="verify the file instead of writing it")
    parser.add_argument("--root", type=Path, help="repository root (defaults to the parent of .python)")
    return parser.parse_args(argv)


def main(argv: list[str] | None = None) -> int:
    arguments = parse_arguments(argv)
    root = (arguments.root or Path(__file__).resolve().parents[1]).resolve()
    mode = "check" if arguments.check else "write"
    try:
        content = render(root)
        target = root / OUTPUT
        if arguments.check:
            if not target.is_file() or target.read_text(encoding="utf-8") != content:
                raise NoticesError(f"{OUTPUT} is stale: run py .python/generate_third_party_notices.py")
        else:
            target.write_text(content, encoding="utf-8", newline="\n")
    except NoticesError as error:
        print(f"NOTICES_ERROR {error}")
        return 1
    hosts = content.count("| `libs/")
    print(f"NOTICES_OK host={hosts} maven={content.count('| `') - hosts} notices={len(NOTICE_TEXTS)} mode={mode}")
    return 0


if __name__ == "__main__":
    sys.exit(main())
