#!/bin/bash

sync_jar(){
    configpath=$(cd `dirname $0`; pwd)
    cd ${configpath%web/config*}
    scp -r output/* mdev:~/lg-hospital-server
}




restart_robot(){
    ssh mdev << eeooff

    waitForUp() {
    idx=1
    while ((idx < 30))
    do
        result=`curl -s -l -m 3 -o /dev/null -w "%{http_code}" localhost:8881/hospital/health/isAlive`
        echo "the ${idx}th times trys to connect to im service. return http code is ${result}"
        if [ ${result} -eq "200" ]; then
            echo "successfully restart lg hospital backend service."
            break;
        fi
        ((idx++))
        sleep 1s
    done
    if ((idx >= 30));then
        echo "lg hospital backend service may have not been started,Please check!"
        exit 1
    fi
  }

    cp -r /home/project/lg-hospital-server/* /data/webapps/lg-hospital-server/

    ls /data/webapps/lg-hospital-server -al

     echo "before restart lg-hospital-server ps ID:"
     ps -aux|grep health-lg-hospital-backend-0.0.1-SNAPSHOT.jar|grep -v grep|awk '{print $2}'


    sudo svc -d /service/lg-hospital-server

    sudo svstat /service/lg-hospital-server

    sudo svc -u /service/lg-hospital-server

    #waitForUp

    echo "after restart lg-hospital-server ps ID:"
    ps -aux|grep health-lg-hospital-backend-0.0.1-SNAPSHOT.jar|grep -v grep|awk '{print $2}'


    exit
eeooff
    echo "done!"
}

sync_jar

echo "sync jar to remote successful"

restart_robot
