#!/bin/bash

#init environment
init(){
  configpath=$(cd `dirname $0`; pwd)
  cd ${configpath%config*}
  echo `pwd`
  if [ ! -d "data" ]; then
   mkdir -p data
  fi
  chmod 775 data
  if [ ! -d "logs" ]; then
   mkdir -p logs
  fi
  echo "data directory prepared."
}


# start robot application
start(){
     TIME_ZONE="-Duser.timezone=GMT+8"
     GC_METHOD="-XX:+UseConcMarkSweepGC -XX:+UseParNewGC -XX:+DisableExplicitGC"
     GC_SIZE="-Xmx2g -Xms2g -XX:NewRatio=1"
     GC_LOG="-XX:+PrintGC -XX:+PrintGCDetails -XX:+PrintGCDateStamps -XX:+PrintHeapAtGC -Xloggc:logs/gc.log"
     JAVA_DEBUG="-Xdebug -Xrunjdwp:transport=dt_socket,server=y,suspend=n,address=8001"
     exec java $TIME_ZONE $JAVA_DEBUG ${GC_SIZE} ${GC_METHOD} ${GC_LOG} -jar health-lg-hospital-backend-0.0.1-SNAPSHOT.jar
  }

# wait for im service ready
waitForImServer(){
    idx=1
    while ((idx < 30))
    do
        result=`curl -s -l -m 3 -o /dev/null -w "%{http_code}" localhost:8888/robot/user_info -X POST`
        echo "the ${idx}th times trys to connect to im service. return http code is ${result}"
        if [ ${result} -eq "200" ]; then
            echo "successfully connected to im service."
            break;
        fi
        ((idx++))
        sleep 1s
    done
    if ((idx >= 30));then
        echo "Im service may have not been started,Please check!"
        exit 1
    fi
}


echo "startup robot server."

waitForImServer

init

start

