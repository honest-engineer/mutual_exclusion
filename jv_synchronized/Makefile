JAVAC = javac
JFLAGS = -cp .

# 全ターゲットをリスト化
TESTS = Test11.class Test12.class Test13.class \
        Test21.class Test22.class Test23.class \
        Test31.class

# デフォルトターゲット(単にmakeと打ったときにTESTSすべてをビルド)
all: $(TESTS)

# パターンルール(%.class: %.java)を使って記述を共通化
# 全てのTest*.classは、対応する.javaとMyClass.classに依存
Test%.class: Test%.java MyClass.class
	$(JAVAC) $(JFLAGS) $<

# MyClassのビルド規則
MyClass.class: MyClass.java
	$(JAVAC) $(JFLAGS) MyClass.java

# クラスファイルの削除
clean:
	rm -f *.class

# 擬似ターゲットの宣言 ("all"、"clean"というファイルが偶然存在してもmake all、make cleanが実行できるように)
.PHONY: all clean
