package org.openmobile.agent;

import java.util.List;
public final class ContactNameMatcherHostTest {
    private static int count;
    private static void same(int wanted, int got, String description) {
        count++;
        if (wanted != got) throw new AssertionError(description + " expected " + wanted + " got " + got);
    }
    public static void main(String[] args) {
        same(2, ContactNameMatcher.rank("lyx", "lyx"), "exact");
        same(2, ContactNameMatcher.rank("LYX", "lyx"), "case folding");
        same(2, ContactNameMatcher.rank("ｌｙｘ", "lyx"), "fullwidth letters");
        same(1, ContactNameMatcher.rank("lyx", "lyx(11.28)"), "requested example");
        same(1, ContactNameMatcher.rank("lyx", "LYX（11.28）"), "fullwidth parentheses");
        same(1, ContactNameMatcher.rank("lyx", "lyx (11.28) "), "space and suffix");
        same(1, ContactNameMatcher.rank("lyx", "lyx(11.28)(同学)"), "multiple suffixes");
        same(2, ContactNameMatcher.rank("lyx (11.28)", "LYX（11.28）"), "full name normalization");
        same(0, ContactNameMatcher.rank("lyx(11.28)", "lyx(12.01)"), "full nickname must not broaden");
        same(0, ContactNameMatcher.rank("lyx", "alyx(11.28)"), "no substring");
        same(0, ContactNameMatcher.rank("lyx", "lyx2(11.28)"), "no arbitrary prefix");
        same(0, ContactNameMatcher.rank("lyx", "lyx(11.28) other"), "not trailing metadata");
        same(0, ContactNameMatcher.rank("lyx", "lyx()"), "no empty metadata");
        same(0, ContactNameMatcher.rank("lyx", "lyx11.28"), "no unmarked suffix");
        same(0, ContactNameMatcher.rank("", "lyx"), "no blank query");
        same(0, ContactNameMatcher.rank("lyx", null), "no empty result");
        same(0, ContactNameMatcher.choose("lyx", List.of("lyx(11.28)")), "unique alias chosen");
        same(1, ContactNameMatcher.choose("lyx", List.of("lyx(11.28)", "lyx")), "full exact name preferred");
        same(-2, ContactNameMatcher.choose("lyx", List.of("lyx(11.28)", "lyx(12.01)")), "ambiguous alias");
        same(-2, ContactNameMatcher.choose("lyx", List.of("lyx(11.28)", "lyx(11.28)")), "duplicate contact rows");
        same(-2, ContactNameMatcher.choose("lyx", List.of("lyx", "LYX")), "ambiguous full names");
        same(1, ContactNameMatcher.choose("lyx", List.of("alyx", "lyx(11.28)", "lyx2")), "only valid candidate");
        same(-1, ContactNameMatcher.choose("lyx", List.of("alyx", "lyx2")), "no match");
        same(2, ContactNameMatcher.choose("lyx", List.of("lyx(11.28)", "lyx(12.01)", "lyx")), "exact overrides alias ambiguity");
        same(-1, ContactNameMatcher.choose("lyx(11.28)", List.of("lyx", "lyx(12.01)")), "no alternate full contact");
        same(80, ContactNameMatcher.similarity("alex", "alex1"), "insertion at exact threshold");
        same(80, ContactNameMatcher.similarity("alice", "alixe"), "one substitution at 80%");
        same(80, ContactNameMatcher.similarity("alice", "alcie"), "adjacent typo at 80%");
        same(75, ContactNameMatcher.similarity("alex", "alix"), "below 80%");
        same(83, ContactNameMatcher.similarity("abcdef", "abcdeg"), "above threshold");
        same(100, ContactNameMatcher.similarity("lyx", "lyx(11.28)"), "remark excluded from short-name score");
        same(1, ContactNameMatcher.rank("alice", "alixe"), "80% accepted");
        same(1, ContactNameMatcher.rank("alice", "alixe(同学)"), "80% base name with remark");
        same(0, ContactNameMatcher.rank("alex", "alix"), "75% rejected");
        same(1, ContactNameMatcher.rank("张小明同学", "张小铭同学"), "Unicode character similarity");
        same(0, ContactNameMatcher.rank("张小明", "张小铭"), "short name typo below threshold");
        same(0, ContactNameMatcher.rank("alice(11.28)", "alice(11.29)"), "explicit distinguishing metadata preserved");
        same(1, ContactNameMatcher.rank("alice(11.28)", "alixe(11.28)"), "same metadata with valid typo score");
        same(0, ContactNameMatcher.choose("alice", List.of("alixe")), "one threshold candidate");
        same(-2, ContactNameMatcher.choose("alice", List.of("alixe", "alice1")), "multiple 80% candidates stop");
        same(2, ContactNameMatcher.choose("alice", List.of("alixe", "alice1", "alice")), "exact remains preferred");
        same(3, ContactNameMatcher.searchKeys("alice").size(), "bounded original plus prefix/suffix search");
        same(1, ContactNameMatcher.searchKeys("lyx").size(), "no excessively short search fallback");
        same(1, ContactNameMatcher.searchKeys("alice(11.28)").size(), "no broad search when explicit metadata provided");
        System.out.println("PASS ContactNameMatcherHostTest: " + count + " assertions");
    }
}
