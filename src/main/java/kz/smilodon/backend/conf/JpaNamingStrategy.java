package kz.smilodon.backend.conf;

import org.hibernate.boot.model.naming.Identifier;
import org.hibernate.boot.model.naming.PhysicalNamingStrategySnakeCaseImpl;
import org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;

public class JpaNamingStrategy extends PhysicalNamingStrategySnakeCaseImpl {

    @Override
    public Identifier toPhysicalTableName(Identifier identifier, JdbcEnvironment jdbcEnvironment) {
        final String tableName = identifier.getText() + "_t";
        Identifier modifiedIdentifier = super.toPhysicalTableName(identifier, jdbcEnvironment);

        return new Identifier( null, false );
    }

}
