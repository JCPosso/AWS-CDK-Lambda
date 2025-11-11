# AWS CDK – Hello World Lambda

## Descripción del proyecto

Este proyecto fue desarrollado como parte del reto **AWS CDK – Hello World**.
El objetivo es aprender a usar **AWS Cloud Development Kit (CDK)** para crear infraestructura como código (IaC), desplegando una **función AWS Lambda** y exponiéndola mediante una **Function URL**, todo desde un proyecto CDK implementado en **Java**.

La función Lambda responde `"Hello World!"` al ser invocada, demostrando el despliegue completo desde CDK hasta AWS Lambda.

---

## Tecnologías utilizadas

- **AWS CDK v2**
- **Java 17**
- **AWS Lambda (Node.js 20 runtime)**
- **CloudFormation**
- **AWS IAM (LabRole)**
- **Git y GitHub**

---

## Estructura del proyecto

```
.
├── src/
│   └── main/
│       └── java/
│           └── com/myorg/
│               ├── HelloCdkApp.java
│               └── HelloCdkStack.java
├── pom.xml
├── README.md
└── cdk.json
```

---

### **1️⃣ Instalación de AWS CDK CLI**

Se instaló AWS CDK de manera global y se verificó la versión:

```bash
npm install -g aws-cdk
cdk --version
```
![Instalación de CDK](img/install_cdk.png)

---

### **Inicialización del proyecto en Java**

Se creó un nuevo proyecto CDK utilizando el lenguaje **Java**:

```bash
mkdir hello-cdk
cd hello-cdk
cdk init app --language java
```
![Inicialización del proyecto](img/cdk_init_java.png)

---

### **Lambda**

En el archivo `HelloCdkStack.java` se agregó el siguiente código:

```java
public HelloCdkStack(final Construct scope, final String id, final StackProps props) {
    super(scope, id, props);

    Function myFunction = Function.Builder.create(this, "HelloWorldFunction")
        .runtime(Runtime.NODEJS_20_X)
        .handler("index.handler")
        .code(Code.fromInline(
            "exports.handler = async function(event) {" +
            " return {" +
            " statusCode: 200," +
            " body: JSON.stringify('Hello World!')" +
            " };" +
            "};"))
        .role(Role.fromRoleArn(this, "LabRole", "arn:aws:iam::646981656470:role/LabRole"))
        .build();

    FunctionUrl myFunctionUrl = myFunction.addFunctionUrl(FunctionUrlOptions.builder()
        .authType(FunctionUrlAuthType.NONE)
        .build());

    CfnOutput.Builder.create(this, "myFunctionUrlOutput")
        .value(myFunctionUrl.getUrl())
        .build();
}
```
---

### **Síntesis y despliegue del stack**

Se ejecutaron los siguientes comandos para generar la plantilla de CloudFormation y desplegar la infraestructura:

```bash
cdk bootstrap
cdk synth
cdk deploy
```

![CDK](img/cdk_boostrap.png)
![CDK](img/cdk_synth.png)
![CDK](img/cdk_deploy_1.png)
![CDK](img/cdk_deploy.png)

---

### **Verificación del stack en CloudFormation**

Después del despliegue exitoso, el stack **HelloCdkStack** aparece en la consola de AWS CloudFormation.

![CloudFormation](img/cdk_stack_created.png)

---

### **Prueba de la Function URL**

Se accedió a la URL generada desde CDK, obteniendo la respuesta:

```json
"Hello World!"
```

![Lambda funcionando](img/created_lambda.png)

---

## 👤 Autor

**Juan Camilo Posso**
AYGO - AWS Cloud Development
2025

