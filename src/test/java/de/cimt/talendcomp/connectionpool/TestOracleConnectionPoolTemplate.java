package de.cimt.talendcomp.connectionpool;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.nio.file.Paths;

import org.junit.BeforeClass;
import org.junit.Test;

import de.jlo.talendcomp.javajet.JetComponent;
import de.jlo.talendcomp.javajet.mock.FakeNode;

/**
 * Checks the JDBC URL tOracleConnectionPool generates for the connection types
 * service name and SID.
 */
public class TestOracleConnectionPoolTemplate {

	private static JetComponent component;

	@BeforeClass
	public static void loadComponent() {
		component = JetComponent.load(Paths.get("src/main/components/tOracleConnectionPool"));
	}

	@Test
	public void testServiceNameIsDefault() {
		FakeNode node = component.createNode("tOracleConnectionPool_1");
		String code = component.generate(JetComponent.BEGIN, node);
		assertTrue(code, code.contains("\"jdbc:oracle:thin:@//\"+\"127.0.0.1\"+\":\"+\"1521\"+\"/\"+\"XE\""));
		assertFalse(code, code.contains("jdbc:oracle:thin:@\"+"));
	}

	@Test
	public void testSid() {
		FakeNode node = component.createNode("tOracleConnectionPool_1");
		node.setParam("CONNECTION_TYPE", "ORACLE_SID");
		String code = component.generate(JetComponent.BEGIN, node);
		assertTrue(code, code.contains("\"jdbc:oracle:thin:@\"+\"127.0.0.1\"+\":\"+\"1521\"+\":\"+\"XE\""));
		assertFalse(code, code.contains("jdbc:oracle:thin:@//"));
	}

}
