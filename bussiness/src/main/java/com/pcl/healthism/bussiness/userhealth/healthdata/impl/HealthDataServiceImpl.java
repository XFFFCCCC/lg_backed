package com.pcl.healthism.bussiness.userhealth.healthdata.impl;

import com.pcl.healthism.bussiness.userhealth.healthdata.HealthDataService;
import com.pcl.healthism.bussiness.userhealth.healthdata.dto.HealthDataRequest;
import com.pcl.healthism.dao.mongodb.mapper.HealthDataMapper;
import com.pcl.healthism.dao.mongodb.po.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import static org.springframework.data.mongodb.core.query.Criteria.where;


@Service
@Slf4j
@RequiredArgsConstructor
public class HealthDataServiceImpl implements HealthDataService {

    private final HealthDataMapper healthDataMapper;

    private final MongoTemplate mongoTemplate;

    private final ApplicationEventPublisher publisher;


    public boolean checkOk(HealthDataRequest request)
    {
        if(request.getMember()!=null)
        {
            return true;
        }
        return false;
    }

    @Override
    public void setHealthData(HealthDataRequest request)
    {
        if(!checkOk(request))
        {
            return ;
        }

        HealthDataPO healthDataPO = new HealthDataPO();
        healthDataPO.setId(request.getId());
        healthDataPO.setMachineId(request.getMachineId());
        healthDataPO.setUnitNo(request.getUnitNo());
        healthDataPO.setUnitName(request.getUnitName());
        healthDataPO.setDoctorId(request.getDoctorId());
        healthDataPO.setDoctorName(request.getDoctorName());
        healthDataPO.setMacAddr(request.getMacAddr());
        healthDataPO.setRecordNo(request.getRecordNo());
        healthDataPO.setMeasureTime(request.getMeasureTime());
        healthDataPO.setDeviceType(request.getDeviceType());
        healthDataPO.setReportURL(request.getReportURL());
        healthDataPO.setLoginType(request.getLoginType());
        healthDataPO.setContent(request.getContent());
        healthDataPO.setSource(request.getSource());

        Member member= new Member();
        BeanUtils.copyProperties(request.getMember(),member);
        healthDataPO.setMember(member);

        if(request.getHeight()!=null)
        {
            Height height =new Height();
            BeanUtils.copyProperties(request.getHeight(),height);
            healthDataPO.setHeight(height);
            this.publisher.publishEvent(new HealthDataEvent(this, request.getMember(),"height", height));
        }

        if(request.getFat()!=null)
        {
            Fat fat = new Fat();
            BeanUtils.copyProperties(request.getFat(),fat);
            healthDataPO.setFat(fat);
            this.publisher.publishEvent(new HealthDataEvent(this, request.getMember(),"fat", fat));
        }

        if(request.getMinFat()!=null)
        {
            MinFat minFat = new MinFat();
            BeanUtils.copyProperties(request.getMinFat(),minFat);
            healthDataPO.setMinFat(minFat);
            this.publisher.publishEvent(new HealthDataEvent(this, request.getMember(),"minFat", minFat));
        }

        if(request.getBloodPressure()!=null)
        {
            BloodPressure bloodPressure = new BloodPressure();
            BeanUtils.copyProperties(request.getBloodPressure(),bloodPressure);
            healthDataPO.setBloodPressure(bloodPressure);
            this.publisher.publishEvent(new HealthDataEvent(this, request.getMember(),"bloodPressure", bloodPressure));
        }

        if(request.getBloodOxygen()!=null)
        {
            BloodOxygen bloodOxygen = new BloodOxygen();
            BeanUtils.copyProperties(request.getBloodOxygen(),bloodOxygen);
            healthDataPO.setBloodOxygen(bloodOxygen);
            this.publisher.publishEvent(new HealthDataEvent(this, request.getMember(),"bloodOxygen", bloodOxygen));
        }

        if(request.getEcg()!=null)
        {
            Ecg ecg = new Ecg();
            BeanUtils.copyProperties(request.getEcg(),ecg);
            healthDataPO.setEcg(ecg);
            this.publisher.publishEvent(new HealthDataEvent(this, request.getMember(),"ecg", ecg));
        }

        if(request.getPeEcg()!=null)
        {
            PEEcg peEcg = new PEEcg();
            BeanUtils.copyProperties(request.getPeEcg(),peEcg);
            healthDataPO.setPeEcg(peEcg);
            this.publisher.publishEvent(new HealthDataEvent(this, request.getMember(),"peEcg", peEcg));
        }

        if(request.getTemperature()!=null)
        {
            Temperature temperature = new Temperature();
            BeanUtils.copyProperties(request.getTemperature(),temperature);
            healthDataPO.setTemperature(temperature);
            this.publisher.publishEvent(new HealthDataEvent(this, request.getMember(),"temperature", temperature));
        }

        if(request.getWhr()!=null)
        {
            Whr whr = new Whr();
            BeanUtils.copyProperties(request.getWhr(),whr);
            healthDataPO.setWhr(whr);
            this.publisher.publishEvent(new HealthDataEvent(this, request.getMember(),"whr", whr));
        }

        if(request.getBloodSugar()!=null)
        {
            BloodSugar bloodSugar = new BloodSugar();
            BeanUtils.copyProperties(request.getBloodSugar(),bloodSugar);
            healthDataPO.setBloodSugar(bloodSugar);
            this.publisher.publishEvent(new HealthDataEvent(this, request.getMember(),"bloodSugar", bloodSugar));
        }

        if(request.getComprehensiveData()!=null)
        {
            ComprehensiveData comprehensiveData = new ComprehensiveData();
            BeanUtils.copyProperties(request.getComprehensiveData(),comprehensiveData);
            healthDataPO.setComprehensiveData(comprehensiveData);
            this.publisher.publishEvent(new HealthDataEvent(this, request.getMember(),"comprehensiveData", comprehensiveData));
        }

        if(request.getUa()!=null)
        {
            Ua ua = new Ua();
            BeanUtils.copyProperties(request.getUa(),ua);
            healthDataPO.setUa(ua);
            this.publisher.publishEvent(new HealthDataEvent(this, request.getMember(),"ua", ua));
        }

        if(request.getChol()!=null)
        {
            Chol chol = new Chol();
            BeanUtils.copyProperties(request.getChol(),chol);
            healthDataPO.setChol(chol);
            this.publisher.publishEvent(new HealthDataEvent(this, request.getMember(),"chol", chol));
        }

        if(request.getBloodFat()!=null)
        {
            BloodFat bloodFat = new BloodFat();
            BeanUtils.copyProperties(request.getBloodFat(),bloodFat);
            healthDataPO.setBloodFat(bloodFat);
            this.publisher.publishEvent(new HealthDataEvent(this, request.getMember(),"bloodFat", bloodFat));
        }

        if(request.getCardiovascular()!=null)
        {
            Cardiovascular cardiovascular = new Cardiovascular();
            BeanUtils.copyProperties(request.getCardiovascular(),cardiovascular);
            healthDataPO.setCardiovascular(cardiovascular);
            this.publisher.publishEvent(new HealthDataEvent(this, request.getMember(),"cardiovascular", cardiovascular));
        }

        if(request.getBmd()!=null)
        {
            BMD bmd = new BMD();
            BeanUtils.copyProperties(request.getBmd(),bmd);
            healthDataPO.setBmd(bmd);
            this.publisher.publishEvent(new HealthDataEvent(this, request.getMember(),"bmd", bmd));
        }

        if(request.getAlcohol()!=null)
        {
            Alcohol alcohol = new Alcohol();
            BeanUtils.copyProperties(request.getAlcohol(),alcohol);
            healthDataPO.setAlcohol(alcohol);
            this.publisher.publishEvent(new HealthDataEvent(this, request.getMember(),"alcohol", alcohol));
        }

        if(request.getLung()!=null)
        {
            Lung lung = new Lung();
            BeanUtils.copyProperties(request.getLung(),lung);
            healthDataPO.setLung(lung);
            this.publisher.publishEvent(new HealthDataEvent(this, request.getMember(),"lung", lung));
        }

        if(request.getHb()!=null)
        {
            Hb hb = new Hb();
            BeanUtils.copyProperties(request.getHb(),hb);
            healthDataPO.setHb(hb);
            this.publisher.publishEvent(new HealthDataEvent(this, request.getMember(),"hb", hb));
        }

        if(request.getUrinalysis()!=null)
        {
            Urinalysis urinalysis = new Urinalysis();
            BeanUtils.copyProperties(request.getUrinalysis(),urinalysis);
            healthDataPO.setUrinalysis(urinalysis);
            this.publisher.publishEvent(new HealthDataEvent(this, request.getMember(),"urinalysis", urinalysis));
        }

        if(request.getHeartRate()!=null)
        {
            List<HeartRate> heartRate = new ArrayList<>();
            BeanUtils.copyProperties(request.getHeartRate(),heartRate);
            healthDataPO.setHeartRate(heartRate);
            this.publisher.publishEvent(new HealthDataEvent(this, request.getMember(),"heartRate", heartRate));
        }

        HealthDataPO n = healthDataMapper.insert(healthDataPO);
        log.info(""+n);
    }


    @Override
    public List<HealthDataPO> findUserHealthData(HealthDataRequest request) {
        Sort sort = new Sort(Sort.Direction.DESC,"MeasureTime");
        Criteria criteria= where("Member.Mobile").is(request.getMember().getMobile());
        Query query = new Query(criteria);
        List<HealthDataPO> info= mongoTemplate.find(query.with(sort).limit(1), HealthDataPO.class);
        log.info("{}"+info);
        return info;
    }
}