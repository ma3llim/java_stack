package PracticeProblems.Collectors;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class ConvertListintoSetAndMap {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 2, 3, 4, 5, 5, 6));
        Set<Integer> setList = list.stream().collect(Collectors.toSet());
        Map<Integer, Integer> mapList = list.stream().collect(Collectors.toMap(n -> n, n -> 1,
                (oldValue, newValue) -> oldValue + newValue));

        System.out.println(setList);
        System.out.println(mapList);
    }
}
