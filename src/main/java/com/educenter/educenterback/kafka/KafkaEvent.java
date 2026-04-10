package com.educenter.educenterback.kafka;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class KafkaEvent<T> {

    private KafkaMetaData metadata;

    private T payload;

}
