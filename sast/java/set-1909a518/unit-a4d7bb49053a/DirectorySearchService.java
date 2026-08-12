// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that resolves corporate directory entries by login identifier.
package t3e1222.u831b59;

import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;
import javax.naming.Context;
import javax.naming.NamingEnumeration;
import javax.naming.NamingException;
import javax.naming.directory.DirContext;
import javax.naming.directory.InitialDirContext;
import javax.naming.directory.SearchControls;
import javax.naming.directory.SearchResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DirectorySearchService {

    private static final String BASE_DN = "ou=people,dc=example,dc=com";

    @GetMapping("/api/directory/search")
    public List<String> findUser(@RequestParam("uid") String uid) throws NamingException {
        Hashtable<String, String> env = new Hashtable<>();
        env.put(Context.INITIAL_CONTEXT_FACTORY, "com.sun.jndi.ldap.LdapCtxFactory");
        env.put(Context.PROVIDER_URL, "ldap://directory.internal:389");
        DirContext context = new InitialDirContext(env);

        SearchControls controls = new SearchControls();
        controls.setSearchScope(SearchControls.SUBTREE_SCOPE);
        String filter = "(&(objectClass=person)(uid={0}))";
        NamingEnumeration<SearchResult> hits =
                context.search(BASE_DN, filter, new Object[] {uid}, controls);

        List<String> names = new ArrayList<>();
        while (hits.hasMore()) {
            names.add(hits.next().getNameInNamespace());
        }
        return names;
    }
}
