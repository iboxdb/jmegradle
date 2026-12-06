package com.mygame;

import java.util.Date;

import com.jme3.app.SimpleApplication;
import com.jme3.material.Material;
import com.jme3.math.ColorRGBA;
import com.jme3.niftygui.NiftyJmeDisplay;
import com.jme3.scene.Geometry;
import com.jme3.scene.shape.Box;

import de.lessvoid.nifty.Nifty;
import de.lessvoid.nifty.builder.LayerBuilder;
import de.lessvoid.nifty.builder.PanelBuilder;
import de.lessvoid.nifty.builder.ScreenBuilder;
import de.lessvoid.nifty.builder.TextBuilder;
import de.lessvoid.nifty.controls.button.builder.ButtonBuilder;
import de.lessvoid.nifty.elements.render.TextRenderer;
import de.lessvoid.nifty.screen.DefaultScreenController;
import de.lessvoid.nifty.screen.Screen;
import iboxdb.localserver.Ason;
import iboxdb.localserver.CommitResult;
import iboxdb.localserver.IBox;

/**
 * Shared game code. Keep platform APIs in their launcher modules.
 */
public class Main extends SimpleApplication {
    private Geometry cube;

    @Override
    public void simpleInitApp() {
        cube = new Geometry("Welcome", new Box(1, 1, 1));
        Material material = new Material(assetManager, "Common/MatDefs/Misc/Unshaded.j3md");
        material.setColor("Color", new ColorRGBA(0.01f, 0.1f, 0.01f, 1f));
        cube.setMaterial(material);
        rootNode.attachChild(cube);
        viewPort.setBackgroundColor(new ColorRGBA(0.0f, 0.0f, 0.0f, 1f));
        flyCam.setMoveSpeed(5f);

        NiftyJmeDisplay niftyJmeDisplay = NiftyJmeDisplay.newNiftyJmeDisplay(assetManager, inputManager,
                audioRenderer, guiViewPort);
        Nifty nifty = niftyJmeDisplay.getNifty();
        createIntroScreen(nifty);
        guiViewPort.addProcessor(niftyJmeDisplay);
        nifty.gotoScreen("start");

        flyCam.setEnabled(false);
        inputManager.setCursorVisible(true);
        setDisplayStatView(false);
    }

    @Override
    public void simpleUpdate(float timePerFrame) {
        inputManager.setCursorVisible(true);
        cube.rotate(0.2f * timePerFrame, 0.5f * timePerFrame, 0);
    }

    @Override
    public void destroy() {
        super.destroy();
        App.destroy();
    }

    public static class MenuButtonController extends DefaultScreenController {

        public String getText() {
            return new Date().toString();
        }

        public void onClick() {
            try (IBox box = App.cube()) {
                String Count = App.Count;
                Ason ason = box.d("Table", 1L).replace(Ason.class);
                Long l = ason.set(Count);
                if (l == null) {
                    l = 0L;
                }
                ason.set(Count, l + 1L);
                CommitResult cr = box.commit();
            }
            String text = App.auto.count("from Table") + " \r\n ";
            text += App.auto.select("from Table limit 0 , 1").toString();
            var e = nifty.getCurrentScreen().findElementById("tb");
            e.getRenderer(TextRenderer.class).setText(text);
        }
    }

    private static Screen createIntroScreen(final Nifty nifty) {
        Screen screen = new ScreenBuilder("start") {
            {
                controller(new MenuButtonController());
                layer(new LayerBuilder("layer") {
                    {
                        childLayoutCenter();
                        panel(new PanelBuilder() {
                            {
                                alignCenter();
                                valignCenter();
                                childLayoutHorizontal();
                                width("640px");
                                panel(new PanelBuilder() {
                                    {
                                        width("300px");
                                        height("256px");
                                        childLayoutCenter();
                                        text(new TextBuilder("tb") {
                                            {
                                                text(" ${CALL.getText()} ");
                                                alignCenter();
                                                valignCenter();
                                                wrap(true);
                                                font("Interface/Fonts/Default.fnt");
                                            }
                                        });
                                    }
                                });
                                panel(new PanelBuilder() {
                                    {
                                        width("300px");
                                        height("256px");
                                        childLayoutCenter();
                                        control(new ButtonBuilder("_") {
                                            {
                                                alignCenter();
                                                valignCenter();
                                                width("250px");
                                                height("240px");
                                                visibleToMouse(true);
                                                interactOnClick("onClick()");
                                                text(new TextBuilder() {
                                                    {
                                                        text("Click Me ....");
                                                        font("Interface/Fonts/Default.fnt");
                                                    }
                                                });
                                            }
                                        });
                                    }
                                });
                            }
                        });
                    }
                });

            }
        }.build(nifty);
        return screen;
    }

}
