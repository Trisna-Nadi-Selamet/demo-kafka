# demo-kafka


//generate run uuid
.\bin\windows\kafka-storage.bat random-uuid

_4PYPJ2gTLia1D5BkSZdFA

get config id
.\bin\windows\kafka-storage.bat format -t _4PYPJ2gTLia1D5BkSZdFA -c .\config\kraft\server.properties


.\bin\windows\kafka-server-start.bat .\config\kraft\server.properties

//create topics
.\bin\windows\kafka-topics.bat --create --topic test --bootstrap-server localhost:9092 --partitions 1 --replication-factor 1

//producer
.\bin\windows\kafka-console-producer.bat --topic test --bootstrap-server localhost:9092

//consumer
.\bin\windows\kafka-console-consumer.bat --topic test --from-beginning --bootstrap-server localhost:9092 