package kr.zone.minus.spring_int.config;

import com.hazelcast.config.Config;
import com.hazelcast.config.JoinConfig;
import com.hazelcast.config.NetworkConfig;
import com.hazelcast.core.Hazelcast;
import com.hazelcast.core.HazelcastInstance;
import com.hazelcast.spring.cache.HazelcastCacheManager;
import org.springframework.cache.CacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class HazelcastConfig {

    @Bean
    public HazelcastInstance hazelcastCacheInstance() {
        Config config = new Config();
        config.setClusterName("hazelcast-cluster");
        config.setInstanceName("hazelcast-instance");
        NetworkConfig networkConfig = config.getNetworkConfig();
        networkConfig.setPort(5701);
        networkConfig.setPortAutoIncrement(true);
        JoinConfig joinConfig = networkConfig.getJoin();
        joinConfig.getTcpIpConfig().setEnabled(false);
        joinConfig.getAwsConfig().setEnabled(false);
        joinConfig.getMulticastConfig()
                .setEnabled(true)
                .setMulticastGroup("224.2.2.3")
                .setMulticastPort(54327);
//        config.getMapConfig("default")
//                .setBackupCount(2)
//                .setTimeToLiveSeconds(3600);
//        config.getJetConfig()
//                .setEnabled(true);
        return Hazelcast.newHazelcastInstance(config);
    }

    @Bean
    public CacheManager cacheManager(HazelcastInstance hazelcastCacheInstance) {
        return new HazelcastCacheManager(hazelcastCacheInstance);
    }
}
