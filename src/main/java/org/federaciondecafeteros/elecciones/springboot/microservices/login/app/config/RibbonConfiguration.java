package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.config;

import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.util.MyServerList;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.context.annotation.Bean;

import com.netflix.client.config.IClientConfig;
import com.netflix.loadbalancer.ServerList;

public class RibbonConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public ServerList<?> ribbonServerList(IClientConfig config) {
        MyServerList myserverLis = new MyServerList(discoveryClient);
        myserverLis.initWithNiwsConfig(config);
        return myserverLis;
    }
    
    @Autowired
    private DiscoveryClient discoveryClient;
}
