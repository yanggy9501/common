package com.freeing.common.pipeline;


public class InboundHandlerTest {


    public static void main(String[] args) {
        ProcessPipeline pipeline = new DefaultProcessPipeline()
                .addLast("handle1", new SimpleInboundHandler<apple>() {
            @Override
            public Boolean beforeHandle(ProcessHandlerContext ctx, apple inputParams) throws Exception {
                return Boolean.TRUE;
            }

            @Override
            public void handle(ProcessHandlerContext ctx, apple inputParams) throws Exception {
                String color = inputParams.getColor();
                System.out.println("name: " + inputParams.getName() + "===>" + color);
                pick pick = new pick();
                pick.setColor("blue");
                ctx.fireDoProcess(pick);
            }
        }).addLast("handle2", new SimpleInboundHandler<pick>() {

            @Override
            public void handle(ProcessHandlerContext ctx, pick inputParams) throws Exception {
                System.out.println(ctx.name());
                System.out.println(inputParams.getColor());
                ctx.fireDoProcess(inputParams);
            }

        }).addLast("handle3", new SimpleInboundHandler<apple>() {

            @Override
            public void handle(ProcessHandlerContext ctx, apple inputParams) throws Exception {
                System.out.println(ctx.name());
                System.out.println(inputParams.getColor());
                ctx.fireDoProcess(inputParams);
            }

            @Override
            public void exceptionCaught(ProcessHandlerContext ctx, Throwable cause) {
                System.out.println("you are error =====> "+cause.toString());
            }
        });
        apple apple = new apple();
        apple.setColor("red");
        apple.setName("xiedi");
        pipeline.fireDoProcess(apple);

    }


    public static class apple {
        String name;
        String color;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getColor() {
            return color;
        }

        public void setColor(String color) {
            this.color = color;
        }
    }

    public static class pick {
        String name;
        String color;


        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getColor() {
            return color;
        }

        public void setColor(String color) {
            this.color = color;
        }
    }
}
