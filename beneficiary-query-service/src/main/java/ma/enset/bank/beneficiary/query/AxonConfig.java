package ma.enset.bank.beneficiary.query;
import com.thoughtworks.xstream.XStream;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration
public class AxonConfig {
 @Bean public XStream xStream(){
  XStream x=new XStream();
  x.allowTypesByWildcard(new String[]{"ma.enset.bank.**","org.axonframework.**"});
  return x;
 }
}
