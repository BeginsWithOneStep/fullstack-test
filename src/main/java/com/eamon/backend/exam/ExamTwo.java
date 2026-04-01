package com.eamon.backend.exam;

import lombok.Data;

import java.io.*;

public class ExamTwo {
    public StatisticNode statistic() {
        File file = new File("test-text.txt");
        int lineCnt = 0;
        int letterCnt = 0;
        int numCnt = 0;
        int spaceCnt = 0;
        try (BufferedReader bf = new BufferedReader(new FileReader(file))) {
            String line = null;
            while ((line = bf.readLine()) != null) {
                lineCnt++;
                for (char c : line.toCharArray()) {
                    if ((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z')) {
                        letterCnt++;
                    } else if (c == ' ') {
                        spaceCnt++;
                    } else if (Character.isDigit(c)) {
                        numCnt++;
                    }
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        StatisticNode node = new StatisticNode();
        node.setLetterCnt(letterCnt);
        node.setNumCnt(numCnt);
        node.setSpaceCnt(spaceCnt);
        node.setLineCnt(lineCnt);
        return node;
    }
}

@Data
class StatisticNode {
    private int lineCnt;
    private int letterCnt;
    private int numCnt;
    private int spaceCnt;
}
