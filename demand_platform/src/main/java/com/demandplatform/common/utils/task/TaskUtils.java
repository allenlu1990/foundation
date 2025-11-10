package com.demandplatform.common.utils.task;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class TaskUtils {

    public static final String REDIS_CACHE_NAME = "redisCacheTask";

    public static List<String> getNodeIds(String nodes) {
        String[] split = nodes.split(",");
        ArrayList<String> nodeIds = new ArrayList<>();
        for (String s : split) {
            if (s.contains("-")) {
                String[] split1 = s.split("-");
                List<String> collect = Stream.iterate(Integer.valueOf(split1[0]), x -> ++x)
                        .limit(Integer.valueOf(split1[1]) - Integer.valueOf(split1[0]) + 1).map(v -> v.toString())
                        .collect(Collectors.toList());
                nodeIds.addAll(collect);
            } else {
                nodeIds.add(s);
            }
        }
        return nodeIds;
    }
}
