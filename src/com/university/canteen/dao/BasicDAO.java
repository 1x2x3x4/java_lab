    package com.university.canteen.dao;
    import java.sql.Connection;
    import java.util.List;

    import com.university.canteen.util.JDBCUtilsByDruid;
    import org.apache.commons.dbutils.QueryRunner;
    import org.apache.commons.dbutils.handlers.BeanHandler;
    import org.apache.commons.dbutils.handlers.BeanListHandler;
    import org.apache.commons.dbutils.handlers.ScalarHandler;



    /**
     * 开发BasicDAO 是其他DAO 的父类
     */
    public class BasicDAO<T> { //泛型指定具体类型
        private QueryRunner qr = new QueryRunner();
        //通用的dml方法，针对任意表(数据的插入、更新、删除)
        public int update(String sql, Object... parameters) {
            Connection connection = null;
            try {
                connection = JDBCUtilsByDruid.getConnection();
                //返回一个受影响的行数
                int affected = qr.update(connection, sql, parameters);
                return affected;
            } catch (Exception e) {
                throw new RuntimeException(e);
            } finally {
                JDBCUtilsByDruid.closeCon(null,null,connection);
            }
        }



        /**
         *
         * @param sql sql语句
         * @param clazz 传入的一个类的Class对象
         * @param parameters 给？赋值
         * @return 根据传入的类，返回对应的ArrayList集合
         */
        //返回多个对象(多行)
        public List<T> queryMultiply(String sql, Class<T> clazz, Object... parameters) {
            Connection connection = null;
            try {
                connection = JDBCUtilsByDruid.getConnection();
                List<T> query = qr.query(connection, sql, new BeanListHandler<T>(clazz), parameters);
                return query;
            } catch (Exception e) {
                throw new RuntimeException(e);
            } finally {
                JDBCUtilsByDruid.closeCon(null,null,connection);
            }
        }

        //查询单行多列结果的通用方法
        public T querySingle(String sql, Class<T> clazz, Object... parameters) {
            Connection connection = null;
            try {
                connection = JDBCUtilsByDruid.getConnection();
                T query = qr.query(connection, sql, new BeanHandler<T>(clazz), parameters);
                return query;
            } catch (Exception e) {
                throw new RuntimeException(e);
            } finally {
                JDBCUtilsByDruid.closeCon(null,null,connection);
            }
        }

        //查询单行单列
        public Object queryScalar(String sql, Object... parameters) {
            Connection connection = null;
            try {
                connection = JDBCUtilsByDruid.getConnection();
                Object query = qr.query(connection, sql, new ScalarHandler(), parameters);
                return query;
            } catch (Exception e) {
                throw new RuntimeException(e);
            } finally {
                JDBCUtilsByDruid.closeCon(null,null,connection);
            }
        }
    }
