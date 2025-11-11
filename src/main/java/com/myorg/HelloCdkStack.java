package com.myorg;

import software.constructs.Construct;
import software.amazon.awscdk.CfnOutput;
import software.amazon.awscdk.Stack;
import software.amazon.awscdk.StackProps;
import software.amazon.awscdk.services.iam.Role;
// Import Lambda function
import software.amazon.awscdk.services.lambda.Code;
import software.amazon.awscdk.services.lambda.Function;
import software.amazon.awscdk.services.lambda.FunctionUrl;
import software.amazon.awscdk.services.lambda.FunctionUrlAuthType;
import software.amazon.awscdk.services.lambda.FunctionUrlOptions;
import software.amazon.awscdk.services.lambda.Runtime;
public class HelloCdkStack extends Stack {
    public HelloCdkStack(final Construct scope, final String id) {
        this(scope, id, null);
    }

    public HelloCdkStack(final Construct scope, final String id, final StackProps props) {
        super(scope, id, props);

        // Define the Lambda function resource
        Function myFunction = Function.Builder.create(this, "HelloWorldFunction")
        .runtime(Runtime.NODEJS_20_X) // Provide any supported Node.js runtime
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

        // Define the Lambda function URL resource
        FunctionUrl myFunctionUrl = myFunction.addFunctionUrl(FunctionUrlOptions.builder()
        .authType(FunctionUrlAuthType.NONE)
        .build());

        // Define a CloudFormation output for your URL
        CfnOutput.Builder.create(this, "myFunctionUrlOutput")
        .value(myFunctionUrl.getUrl())
        .build();
    }
}
