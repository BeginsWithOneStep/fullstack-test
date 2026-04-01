package com.eamon.backend.exam;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ExamTest {

    @Test
    public void testExamOne() {
        ExamOne examOne = new ExamOne();
        String src = "1a_2b_3c";
        String dest = "aa_\\UL_bbb_\\UL_cccc";

        assertEquals(dest,  examOne.encode(src));
        assertEquals(src,  examOne.decode(dest));
    }

    @Test
    public void testExamTwo() {
        ExamTwo examTwo = new ExamTwo();
        StatisticNode statisticNode = examTwo.statistic();

        assertEquals(4,statisticNode.getLineCnt());
        assertEquals(8, statisticNode.getNumCnt());
        assertEquals(10, statisticNode.getLetterCnt());
        assertEquals(5, statisticNode.getSpaceCnt());

    }
}
