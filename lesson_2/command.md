kafka-topics --create --topic test-topic --bootstrap-server kafka-broker:9092 --partitions 1 --replication-factor 1

kafka-console-producer --bootstrap-server kafka-broker:9092 --topic test-topic

kafka-console-consumer --bootstrap-server kafka-broker:9092 --topic test-topic