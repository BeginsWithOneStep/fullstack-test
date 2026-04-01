package com.eamon.backend.exam;

import org.springframework.util.StringUtils;

/**
 * (1) 若已知字符串的当前字符不是大于0的数字字符，则复制该字符于新字符串中；
 * (2) 若已知字符串的当前字符是一个数字字符，且它之后没有后继字符，则简单地将它复制到新字符串中；
 * (3) 若已知字符串的当前字符是一个大于0的数字字符，并且还有后继字符，设该数字字符的面值为n，
 *   则将它的后继字符（包括后继字符是一个数字字符）重复复制n+1次到新字符串中；
 * (4) 以上述一次变换为一组，在不同组之间另插入一个下划线'_'用于分隔；
 * (5) 若已知字符串中包含有下划线'_',则变换为”\UL”
 */
public class ExamOne {
    private static final String SP = "_";
    private static final String ST = "\\UL";

    public String encode(String input) {
        if (!StringUtils.hasText(input)) {
            return null;
        }

        StringBuilder result = new StringBuilder();
        int i = 0;
        int length = input.length();

        while (i < length) {
            char c = input.charAt(i);

            // 如果是下划线
            if (c == '_') {
                result.append(ST);
                i++;
                if (i < length) {
                    result.append(SP);
                }
                continue;
            }

            // 如果是数字字符 1-9
            if (isNonZeroNum(c)) {
                int n = Integer.parseInt(c + "");

                // 数字字符后面有后继字符
                if (i + 1 < length) {
                    char nextChar = input.charAt(i + 1);
                    // 下一个字符重复n+1次
                    result.append(String.valueOf(nextChar).repeat(n + 1));
                    i += 2;
                } else {
                    // 数字字符后面没有后续字符
                    result.append(c);
                    i++;
                }
            } else {
                // 非数字字符
                result.append(c);
                i++;
            }

            // 添加分隔符
            if (i < length) {
                result.append(SP);
            }
        }
        return result.toString();
    }

    public String decode(String input) {
        if (!StringUtils.hasText(input)) {
            return null;
        }

        StringBuilder result = new StringBuilder();
        String[] groups = input.split(SP);

        for (String group : groups) {
            if (group.isEmpty()) {
                continue;
            }

            // 处理下划线特殊情况
            if (group.equals(ST)) {
                result.append(SP);
                continue;
            }

            // 普通字符
            if (group.length() == 1) {
                result.append(group);
            } else {
                // 字符重复了n+1次
                int len = group.length();
                char firstChar = group.charAt(0);
                result.append(len - 1).append(firstChar);
            }
        }
        return result.toString();
    }

    private static boolean isNonZeroNum(char c) {
        return c >= '1' && c <= '9';
    }

}
