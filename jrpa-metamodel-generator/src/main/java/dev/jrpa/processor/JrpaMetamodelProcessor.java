package dev.jrpa.processor;

import java.io.IOException;
import java.util.Set;

import javax.annotation.processing.AbstractProcessor;
import javax.annotation.processing.Generated;
import javax.annotation.processing.RoundEnvironment;
import javax.annotation.processing.SupportedAnnotationTypes;
import javax.annotation.processing.SupportedSourceVersion;
import javax.lang.model.SourceVersion;
import javax.lang.model.element.Modifier;
import javax.lang.model.element.TypeElement;
import javax.tools.Diagnostic.Kind;

import com.palantir.javapoet.AnnotationSpec;
import com.palantir.javapoet.JavaFile;
import com.palantir.javapoet.MethodSpec;
import com.palantir.javapoet.TypeSpec;

@SupportedAnnotationTypes({
	"dev.jrpa.JrpaEntity"
})
@SupportedSourceVersion(SourceVersion.RELEASE_17)
public class JrpaMetamodelProcessor extends AbstractProcessor {

	private static final String GENERATOR_CLASS_NAME = JrpaMetamodelProcessor.class.getCanonicalName();

	@Override
	public boolean process(Set<? extends TypeElement> annotations, RoundEnvironment roundEnv) {
		if (annotations.isEmpty() || roundEnv.processingOver()) {
			return false;
		}
		processingEnv.getMessager().printMessage(Kind.NOTE, "Generating metamodel " + roundEnv);
		processingEnv.getMessager().printMessage(Kind.WARNING, String.valueOf(annotations));

		roundEnv.getRootElements().stream().forEach(element -> {
			final var className = element.getSimpleName().toString() + "_";
			final var constructorSpec = MethodSpec.constructorBuilder()
					.addModifiers(Modifier.PRIVATE)
					.build();
			final var generatedSpec = AnnotationSpec.builder(Generated.class)
					.addMember("value", "$S", GENERATOR_CLASS_NAME)
					.build();
			final var metamodelSpec = TypeSpec.classBuilder(className)
					.addModifiers(Modifier.PUBLIC, Modifier.FINAL)
					.addMethod(constructorSpec)
					.addAnnotation(generatedSpec)
					.build();
			final var packageElement = processingEnv.getElementUtils().getPackageOf(element);
			final var packageName = packageElement.isUnnamed() ? "" : packageElement.getQualifiedName().toString();
			final var javaFile = JavaFile.builder(packageName, metamodelSpec)
					.build();
			try (
					final var writer = processingEnv.getFiler().createSourceFile(packageName + "." + className).openWriter()
					) {
				javaFile.writeTo(writer);
			}
			catch (IOException e) {
				// Do something
			}
		});
		return true;
	}

}
